/*
 * Copyright (c) 2024 Red Hat, Inc.
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *   Red Hat, Inc. - initial API and implementation
 */
package com.redhat.devtools.gateway.view

import com.redhat.devtools.gateway.DevSpacesContext
import com.redhat.devtools.gateway.view.steps.DevSpacesWorkspacesStepView
import com.redhat.devtools.gateway.view.steps.DevSpacesServerStepView
import com.redhat.devtools.gateway.view.steps.DevSpacesWizardStep
import com.redhat.devtools.gateway.view.steps.WizardAsyncWork
import com.intellij.openapi.Disposable
import com.intellij.openapi.util.Disposer
import com.intellij.openapi.wm.impl.welcomeScreen.WelcomeScreenUIManager
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.dsl.builder.AlignX
import com.intellij.ui.dsl.builder.RightGap
import com.intellij.ui.dsl.builder.panel
import com.intellij.util.ui.JBUI
import com.intellij.util.ui.components.BorderLayoutPanel
import com.jetbrains.gateway.api.GatewayUI
import java.awt.Component
import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle
import javax.swing.JButton
import javax.swing.JViewport
import javax.swing.ScrollPaneConstants
import javax.swing.Scrollable

class DevSpacesWizardView(
    devSpacesContext: DevSpacesContext,
    private val isBackButtonShownOnFirstStep: Boolean = true,
) : BorderLayoutPanel(), Disposable {

    private companion object {
        const val BUTTON_AREA_PADDING = 4
    }

    private var steps = arrayListOf<DevSpacesWizardStep>()
    private var currentStep = 0

    private var previousButton = JButton()
    private var nextButton = JButton()

    private val stepHost = ScrollableStepHost()

    /**
     * Scrolls the step area when the host is shorter than the step: the daemon flow embeds the wizard
     * in a fixed-height tab that does not scroll, which clipped the bottom-most rows (e.g. the
     * "Save configuration" checkbox) until the user enlarged the dialog. The navigation buttons stay
     * pinned below, so only the step body scrolls.
     */
    private val stepScrollPane = JBScrollPane(stepHost).apply {
        verticalScrollBarPolicy = ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED
        horizontalScrollBarPolicy = ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        border = JBUI.Borders.empty()
        background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
        viewport.background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
    }

    init {
        steps.add(
            DevSpacesServerStepView(
                devSpacesContext = devSpacesContext,
                enableNextButton = { enableNavigationButtons() },
                triggerNextAction = { nextStep() },
            ).also {
                Disposer.register(this, it)
            }
        )
        steps.add(
            DevSpacesWorkspacesStepView(devSpacesContext)
            { enableNavigationButtons() }
                .also {
                    Disposer.register(this, it)
                }
        )
        addToCenter(stepScrollPane)
        addToBottom(createButtons())
        applyStep(0)
    }

    override fun dispose() {
        // Children registered with Disposer are disposed before this runs.
        // Call onDispose for any step that is not itself a Disposable.
        steps.forEach { step ->
            if (step !is Disposable) {
                step.onDispose()
            }
        }
        steps.clear()
    }

    private fun createButtons(): Component {
        return panel {
            separator(background = WelcomeScreenUIManager.getSeparatorColor())
            row {
                label("").resizableColumn().align(AlignX.FILL).gap(RightGap.SMALL)

                previousButton = button("") {
                    previousStep()
                }.align(AlignX.RIGHT).gap(RightGap.SMALL).applyToComponent {
                    background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
                }.component

                nextButton = button("") {
                    nextStep()
                }.align(AlignX.RIGHT).applyToComponent {
                    background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
                }.component
            }
        }.apply {
            background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
            border = JBUI.Borders.empty(BUTTON_AREA_PADDING)
        }
    }

    private fun nextStep() {
        if (currentStep !in steps.indices) return
        val step = steps[currentStep]
        if (!step.isNavigationEnabled()) return

        val asyncWork = step.startAsyncNext()
        when {
            asyncWork != null ->
                runAsyncNext(asyncWork)
            step.onNext() ->
                applyStep(+1)
        }
    }

    private fun runAsyncNext(work: WizardAsyncWork) {
        enableNavigationButtons(false)
        WizardAsyncWork.execute(work) { advance ->
            enableNavigationButtons(true)
            if (advance) {
                applyStep(+1)
            }
        }
    }

    private fun previousStep() {
        if (currentStep !in steps.indices) return
        WizardAsyncWork.invalidatePending()
        if (!steps[currentStep].onPrevious()) return

        if (isFirstStep()) {
            GatewayUI.getInstance().reset()
        } else {
            applyStep(-1)
        }
    }

    private fun applyStep(shift: Int) {
        if (currentStep !in steps.indices) return
        stepHost.setContent(null)

        currentStep += shift
        // The classic flow offers Previous on the first step to return to the welcome screen;
        // inline flows have no welcome panel to return to, so they opt out and hide the button.
        previousButton.isVisible = isBackButtonShownOnFirstStep || currentStep > 0
        if (currentStep !in steps.indices) return
        steps[currentStep].apply {
            stepHost.setContent(component)
            stepScrollPane.viewport.viewPosition = Point(0, 0)
            nextButton.text = nextActionText
            previousButton.text = previousActionText
            onInit()
        }

        enableNavigationButtons()
    }

    private fun enableNavigationButtons(enabled: Boolean? = null) {
        if (!canEnableNavigationButtons(steps.size, currentStep)) {
            return
        }
        val step = steps[currentStep]
        val navigationEnabled = enabled ?: step.isNavigationEnabled()
        previousButton.isEnabled = navigationEnabled
        nextButton.isEnabled = navigationEnabled && step.isNextEnabled()
    }

    private fun isFirstStep(): Boolean {
        return currentStep == 0
    }
}

/**
 * Returns true when [currentStep] is a valid index into a wizard step list of [stepCount].
 * Used to ignore navigation updates after [DevSpacesWizardView.dispose] clears steps.
 */
internal fun canEnableNavigationButtons(stepCount: Int, currentStep: Int): Boolean =
    currentStep in 0 until stepCount

/**
 * Hosts the current wizard step inside the step scroll pane. Tracks the viewport width so the step
 * fills the available width, and tracks the viewport height whenever the step fits: the step keeps
 * filling a roomy host exactly as it did when added straight to a `BorderLayout` center, and only
 * keeps its preferred height — scrolling — when the host is too short to show it in full.
 */
internal class ScrollableStepHost : BorderLayoutPanel(), Scrollable {

    private companion object {
        const val SCROLL_UNIT_INCREMENT = 16
    }

    fun setContent(content: Component?) {
        removeAll()
        content?.let { addToCenter(it) }
        revalidate()
        repaint()
    }

    override fun getPreferredScrollableViewportSize(): Dimension = preferredSize

    override fun getScrollableTracksViewportWidth(): Boolean = true

    override fun getScrollableTracksViewportHeight(): Boolean =
        parent is JViewport && parent.height >= preferredSize.height

    override fun getScrollableUnitIncrement(visibleRect: Rectangle, orientation: Int, direction: Int): Int =
        JBUI.scale(SCROLL_UNIT_INCREMENT)

    override fun getScrollableBlockIncrement(visibleRect: Rectangle, orientation: Int, direction: Int): Int =
        visibleRect.height
}
