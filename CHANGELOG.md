<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# gateway-plugin Changelog

## [Unreleased]

## [0.0.22] - 2026-12-04

### 🐛 Bug Fixes

- fix: now works in IDEA 2026.3, new "Connect to Remote" flow ([CRW-14197](https://redhat.atlassian.net/browse/CRW-14197)) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/418
- fix: remote IDE now reconnects loss of connection (network/vpn stop, server process/workspace/pod restart) ([CRW-13910](https://redhat.atlassian.net/browse/CRW-13910)) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/397

### ⬆️ Dependency Updates

- build(deps): Bump com.nimbusds:oauth2-oidc-sdk from 11.38.2 to 11.39 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/408
- build(deps): Bump org.jetbrains.qodana from 2026.2.0 to 2026.2.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/409
- build(deps): Bump mockk from 1.14.11 to 1.14.12 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/406

## [0.0.21] - 2026-11-23

ℹ️  Passed test output is hidden.
   Re-run with -PshowPassed to include PASSED tests in the output.

### ✨ New Features and Enhancements

- feat(editor): detect JetBrains Toolbox workspaces (CRW-13525) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/405
- chore(agent): added kotlin code formatting rules by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/411
- chore(agent): increase agentready rating (CRW-11959) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/384
- chore(refactor): unify Kubernetes watch event types by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/398

### 🐛 Bug Fixes

- fix: apply IDE-published devfile template on restart (CRW-14029) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/399
- fix: detect workspace connection loss immediately (CRW-13909) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/392
- fix: first-time thin client download fails on unstable networks (CRW-12799) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/388
- chore(ci): fix Codecov coverage upload configuration by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/391

### ⬆️ Dependency Updates

- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.22.1 to 2.22.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/373
- build(deps): Bump gradle-wrapper from 9.6.1 to 9.7.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/372
- build(deps): Bump JetBrains/qodana-action from 2026.1.3 to 2026.2.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/380
- build(deps): Bump gradle/actions from 6.3.0 to 6.4.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/379
- build(deps): Bump junit-jupiter from 6.1.2 to 6.1.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/371
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.22.1 to 2.22.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/385
- build(deps): Bump the github-actions group across 1 directory with 2 updates by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/395
- build(deps): Bump gradle-wrapper from 9.7.1 to 9.8.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/386
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.22.2 to 2.22.4 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/394
- build: add detekt and detektBranch linting tasks (CRW-13909) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/396
- build(deps): Bump gradle/actions from 6.4.0 to 6.4.1 in the github-actions group by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/404
- build(deps): Bump gradle-wrapper from 9.8.1 to 9.8.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/402
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.22.3 to 2.22.4 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/401
- build(deps): Bump com.nimbusds:nimbus-jose-jwt from 10.9.1 to 10.10 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/390
- build(deps): upgrade client-java to 28.0.0 on OkHttp 5 (CRW-14128) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/400

## [0.0.20] - 2026-10-09

### ✨ New Features and Enhancements

- enhancement: remote IDE is not responsive enough, feels sluggish, slow (CRW-13358)  by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/378
- enhancement: list all DevWorkspaces, handle inaccessible templates gracefully (CRW-11897) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/359

### 🐛 Bug Fixes

- fix: Gateway: wizard page with workspaces has flickering workspace status icons and buttons (CRW-13522) by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/382
- fix: thin client connection error during slow download by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/366
- fix(clipboard): catch clipboard open failures on Windows (CRW-12883) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/370
- fix(kubeconfig): create new kubeconfig file when none exists (CRW-12054) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/381
- fix: thread pool gets exhausted if connecting to workspace is blocked (CRW-12992) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/377
- fix: add ExponentialBackoff when waiting for the server to be ready & refactored RemoteIDEServer by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/375
- fix: DevWorkspacePods.exec to fail on non-zero exit, timeout, and cancel cleanly (CRW-12138) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/356
- fix: DevWorkspace watcher handling for forbidden namespaces (crw-12318) by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/365
- fix: do not rethrow handled exec errors into parent scope (CRW-12908) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/369

### ⬆️ Dependency Updates

- build(deps): Bump gradle/actions from 6 to 6.2.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/360
- build(deps): Bump com.nimbusds:nimbus-jose-jwt from 10.9 to 10.9.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/354
- build(deps): Bump JetBrains/qodana-action from 2026.1 to 2026.1.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/355
- build(deps): Bump actions/setup-java from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/367
- build(deps): Bump gradle/actions from 6.2.0 to 6.3.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/368
- build(deps): Bump org.jetbrains.qodana from 2026.1.0 to 2026.2.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/351
- build(deps): Bump com.nimbusds:oauth2-oidc-sdk from 11.38 to 11.38.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/347

## [0.0.19] - 2026-08-13

### 🐛 Bug Fixes

- fix: wizard UI stops updating when opened as modal dialog (CRW-12139) by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/358
- fix: route TLS trust probe through IDE HTTP proxy (CRW-12333) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/361
- fix: prevent github from scanning test secrets by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/362

### ⬆️ Dependency Updates

- build(deps): Bump gradle-wrapper from 9.5.0 to 9.6.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/327
- build(deps): Bump junit-jupiter from 6.0.3 to 6.1.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/326
- build(deps): Bump com.nimbusds:oauth2-oidc-sdk from 11.15 to 11.38 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/333
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.21.3 to 2.22.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/331
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.21.3 to 2.22.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/332
- build(deps): Bump junit-jupiter from 6.1.1 to 6.1.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/350
- build(deps): Bump mockk from 1.14.9 to 1.14.11 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/348

## [0.0.18] - 2026-07-28

### ✨ New Features and Enhancements

- feature: allow to run gateway plugin in IDEA/Remote Development (CRW-11741) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/340
- feat: honor IDE HTTP proxy for all clients (CRW-11942) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/343
- feat: remember selected authentication tab in connection wizard by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/336

### 🐛 Bug Fixes

- fix: cancel button hangs during workspace IDE connection (CRW-11729) by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/338
- fix: V0.0.16 can't connect with Openshift Oauth by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/317
- fix: relax che-editor ID detection to match any path segment (CRW-11960) by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/344
- fix: show wizard and insightful error when SSO is unreachable (CRW-11958) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/342
- fix: allow connect by join-link even if kubeconf/current-context points to different cluster (CRW-11729) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/330 
- fix: dont timeout quickly when reconnecting after workspace restart (CRW-11734)  by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/329
- fix: connection wizard may freeze when switching back from browser (CRW-11983) by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/345

## [0.0.17] - 2026-07-13

### ✨ New Features and Enhancements

- feature: replaced password checkbox by inline icon (#23847) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/306
- feature: dont confirm connecting to ws without proj (#23867) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/312

### 🐛 Bug Fixes

- Update CODEOWNERS by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/308
- fix: enable/disable 'Save Config' whenever auth means are changed (#23780) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/305
- fix: dont loose selection when opening&closing cluster list (#23869) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/313
- Add download link on PRs for easier testing by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/315
- fix: allow OAuth and RHSSO auth to be cancelled (#23844) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/311
- fix: removed duplicate code in KubeConfigUpdate. Added tests by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/310
- Skip the `PR comment` job for fork PRs by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/321
- refactor: centralize kubeconfig authentication handling by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/322
- Watcher exception resolved by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/318
- fix: avoid NoSuchMethodError on older stdlib: dont use Duration, fix okhttp to 4.12 (crw-11673) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/328

### ⬆️ Dependency Updates

- build(deps): Bump actions/checkout from 6 to 7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/319
- build(deps): Bump actions/cache from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/320
- build(deps): Bump codecov/codecov-action from 6 to 7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/316
- build(deps): Bump org.jetbrains.kotlinx:kotlinx-serialization-json from 1.6.3 to 1.11.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/300
- build(deps): Bump io.ktor:ktor-server-content-negotiation-jvm from 2.3.7 to 3.4.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/301
- build(deps): Bump com.nimbusds:nimbus-jose-jwt from 9.37 to 10.9 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/299
- build(deps): Bump plugin.serialization from 1.9.22 to 2.3.21 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/302

## [0.0.16] - 2026-05-18

### ✨ New Features and Enhancements

- feat: allow to restart a workspace from local devfile (#23417) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/271
- feat: Gateway: CRW-8927 - Simplify login to the OCP cluster from the Gateway plugin by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/247
- Added auto reconnect functionality by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/295
- feat: allow connect to ws without project by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/282

### 🐛 Bug Fixes

- fix: replace certificates, making sure no real ones exist by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/304
- fix: don't consume SSL cert input stream when cloning api-client (#23842) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/303
- fix: don't error saving kubeconf if it has no preferences (#23839) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/298
- fix: dispose DevSpacesMainView upon exit, no mem leak (#23814) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/283
- fix: refresh workspaces after (was: before) having created a new watch (23813) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/284
- fix: double click listener fires twice by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/285
- fix: Gateway: The DevWorkspaces are named differently on the Wizard vs.  Web Dashboard  #23822 by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/286
- fix: Gateway: Newly created Dev Workspaces don't appear in Select running DevWorkspace wizard page #23821 by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/287

### ⬆️ Dependency Updates

- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.21.0 to 2.21.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/262
- build(deps): Bump org.jetbrains.kotlinx.kover from 0.9.5 to 0.9.7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/259
- build(deps): Bump junit-jupiter from 6.0.2 to 6.0.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/261
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.21.0 to 2.21.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/263
- build(deps): Bump org.jetbrains.kotlin.jvm from 2.2.21 to 2.3.10 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/257
- build(deps): Bump actions/upload-artifact from 6 to 7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/264
- build(deps): Bump gradle-wrapper from 9.3.1 to 9.4.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/272
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.21.1 to 2.21.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/273
- build(deps): Bump org.jetbrains.qodana from 2025.3.1 to 2025.3.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/270
- build(deps): Bump gradle/actions from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/274
- build(deps): Bump jtalk/url-health-check-action from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/275
- build(deps): Bump codecov/codecov-action from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/276
- build(deps): Bump org.jetbrains.kotlin.jvm from 2.3.10 to 2.3.20 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/268
- build(deps): Bump org.jetbrains.intellij.platform from 2.11.0 to 2.13.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/269
- build(deps): Bump org.jetbrains.kotlin.jvm from 2.3.20 to 2.3.21 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/288
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.21.1 to 2.21.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/280
- build(deps): Bump io.kubernetes:client-java from 25.0.0 to 26.0.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/278
- build(deps): Bump org.jetbrains.kotlinx.kover from 0.9.7 to 0.9.8 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/281
- build(deps): Bump org.jetbrains.intellij.platform from 2.13.1 to 2.15.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/290
- build(deps): Bump org.jetbrains.qodana from 2025.3.2 to 2026.1.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/291
- build(deps): Bump gradle-wrapper from 9.4.1 to 9.5.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/292
- build(deps): Bump JetBrains/qodana-action from 2025.3 to 2026.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/289
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.21.2 to 2.21.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/293
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.21.2 to 2.21.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/294
- build(deps): Bump org.jetbrains.intellij.platform from 2.15.0 to 2.16.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/296

## [0.0.15] - 2026-02-11

ℹ️  Passed test output is hidden.
   Re-run with -PshowPassed to include PASSED tests in the output.

### ✨ New Features and Enhancements

- feat: allow to save cluster + token to kubeconf (#23649) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/223
- added tests asserting results of RemoteIDEServer#waitServerReady/Terminated by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/241

### 🐛 Bug Fixes

- fix: display icon when workspace is stopping, terminating (#23681) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/233
- fix: don't throw if selected index is out of bounds (#23678) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/237
- fix: Gateway: Make it possible to restart WS when it cannot be created and launched in a reasonable time by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/219
- fix: Remove duplicating function doWaitServerProjectExists by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/240
- fix: Gateway: Plugin Verifier failures on every new IDE version appearance by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/252
- fix: return current context for a given list of kube configs (#23712) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/243
- fix: allow updating kube config file without contexts, clusters, users (#23714) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/244
- fix: manually merge configs to avoid parsing error (#23731) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/251
- fix: Gateway: IllegalStateException happens when getting the list of … by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/250
- fix: Add tests execution reporting by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/253

### ⬆️ Dependency Updates

- build(deps): bump org.jetbrains.kotlinx.kover from 0.9.3 to 0.9.4 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/230
- build(deps): bump actions/cache from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/235
- build(deps): bump org.jetbrains.qodana from 2025.2.3 to 2025.2.4 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/232
- build(deps): bump actions/upload-artifact from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/234
- build(deps): bump io.mockk:mockk from 1.14.6 to 1.14.7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/229
- build(deps): Bump junit-jupiter from 6.0.1 to 6.0.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/242
- build(deps): Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.20.1 to 2.21.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/245
- build(deps): Bump com.fasterxml.jackson.core:jackson-databind from 2.20.1 to 2.21.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/246
- build(deps): Bump org.jetbrains.intellij.platform from 2.10.5 to 2.11.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/249
- build(deps): Bump gradle-wrapper from 9.2.0 to 9.3.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/248
- build(deps): Bump mockk from 1.14.7 to 1.14.9 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/254
- build(deps): Bump org.assertj:assertj-core from 3.27.6 to 3.27.7 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/255
- build(deps): Bump org.jetbrains.kotlinx.kover from 0.9.4 to 0.9.5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/256
- build(deps): Bump JetBrains/qodana-action from 2025.2 to 2025.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/238
- build(deps): Bump org.jetbrains.qodana from 2025.2.4 to 2025.3.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/239

## [0.0.14] - 2025-12-11

### ✨ New Features and Enhancements

- feat: the workspaces list is auto-updating by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/217
- feat: the servers list is updated when kube config(s) are updated (#23558) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/206
- the Connect button is disabled when the workspace is connected by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/204
- feat: the Start button is added for starting the selected workspace by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/212

### 🐛 Bug Fixes

- fix: stop workspace if server process was stopped (#23579) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/203
- fix: Gateway: Cancelling the connect operation fails and leaks the port forwarding by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/205
- fix: Gateway: Cancelling connection progress while waiting for a DevWorkspace going to a Running/Stopped phase gets blocked by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/220
- fix: allow user to provide cluster URL only (#23654) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/218
- fix: close streams when port forwarding is closed while copying (#23587) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/200

### ⬆️ Dependency Updates

- Update Gradle Wrapper to 9.2 by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/211
- Bump org.jetbrains.intellij.platform from 2.9.0 to 2.10.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/191
- build(deps): bump org.jetbrains.intellij.platform from 2.10.0 to 2.10.4 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/213
- build(deps): bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.20.0 to 2.20.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/214
- build(deps): bump actions/checkout from 5 to 6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/222
- build(deps): bump org.jetbrains.qodana from 2025.2.1 to 2025.2.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/221
- build(deps): bump org.jetbrains.intellij.platform from 2.10.4 to 2.10.5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/224
- build(deps): bump org.jetbrains.changelog from 2.4.0 to 2.5.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/225
- build(deps): bump org.jetbrains.qodana from 2025.2.2 to 2025.2.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/227
- build(deps): bump org.jetbrains.kotlin.jvm from 2.2.20 to 2.2.21 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/201
- build(deps): bump actions/upload-artifact from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/202
- build(deps): bump com.fasterxml.jackson.core:jackson-databind from 2.20.0 to 2.20.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/209
- build(deps): bump org.junit.jupiter:junit-jupiter-engine from 6.0.0 to 6.0.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/210
- build(deps): bump org.junit.platform:junit-platform-launcher from 6.0.0 to 6.0.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/207
- build(deps): bump org.jetbrains.kotlinx:kotlinx-coroutines-core from 1.8.0 to 1.10.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/215
- Bump org.junit.platform:junit-platform-launcher from 1.11.0 to 6.0.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/198

## [0.0.13] - 2025-10-20

### ✨ New Features and Enhancements

- Multi-connection support by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/188
- Double-click on a workspace to connect to it (#23544) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/175
- Icons are used to display a workspace phase by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/178
- Only the workspaces with JetBraisn IDE are listed by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/185
- The progress bar dialogs are consistent across the plugin (#23547) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/171
- Increased wizard borders for nicer looks by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/176
- feature: cluster combobox displays '<cluster name> (<cluster url>)' (#23561) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/179
- disable the 'Connect' button when a stopped workspace is selected (#23566) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/177
- Auto-reconnecting a local IDE to workspace after losing/restoring the network connection by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/190
- avoid connection issues: implemented proper wait for port forwarding by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/173

### 🐛 Bug Fixes

- fix: don't connect if no joinLink, show error (#23549) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/168
- fix: enable/disable connect button upon ws-selection change (#23581) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/182
- fix: don't allow double-click on non-running ws (#23581) by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/183

### 🛠️ Code Improvements

- replaced String.format() by kotlin string templates by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/172

### ⬆️ Dependency Updates

- Bump org.jetbrains.kotlinx.kover from 0.9.2 to 0.9.3 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/192
- Bump org.junit.jupiter:junit-jupiter-api from 5.11.0 to 6.0.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/195
- Bump org.assertj:assertj-core from 3.23.1 to 3.27.6 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/193
- Bump org.jetbrains.kotlinx.kover from 0.9.1 to 0.9.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/174
- Bump gradle/actions from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/186

## [0.0.12] - 2025-09-12

### ✨ New Features and Enhancements

- It's possible to choose a cluster, stored in the local kubeconfig file, from the dropdown box by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/158
- The `KUBECONFIG` environment variable is respected when reading the local kube config by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/141
- It's possible to cancel the ongoing connection attempts by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/166
- When connecting to a cluster, added a progress bar to show the connection process by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/162
- More meaningful error messages on the login step when the OpenShift token has expired or no DevSpaces operator is installed in the cluster #23487 by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/144
- The `Connect` button is now disabled when no workspace is selected by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/153
- A progress indicator is added to unblock the UI at the connection step and to track the connection process #23471 by @vrubezhny in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/145

### 🐛 Bug Fixes

- fix: avoid deadlock when reading remote server status by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/139
- fix: dont freeze when creating the connection by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/140

### 🛠️ Code Improvements

- move Throwable.rootMessage() to helper class by @adietish in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/165

### ⬆️ Dependency Updates

- updated io.kubernetes:client-java:24 by @msivasubramaniaan in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/137
- Bump org.jetbrains.kotlin.jvm from 2.1.21 to 2.2.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/136
- Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.17.1 to 2.19.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/143
- Bump com.fasterxml.jackson.core:jackson-databind from 2.17.1 to 2.19.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/142
- Bump org.jetbrains.changelog from 2.2.1 to 2.3.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/146
- Bump org.jetbrains.intellij.platform from 2.6.0 to 2.7.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/147
- Bump actions/checkout from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/151
- Bump org.jetbrains.changelog from 2.3.0 to 2.4.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/149
- Bump org.jetbrains.intellij.platform from 2.7.0 to 2.7.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/152
- Bump org.jetbrains.qodana from 2025.1.1 to 2025.2.1 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/155
- Bump JetBrains/qodana-action from 2025.1 to 2025.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/154
- Bump org.jetbrains.intellij.platform from 2.7.1 to 2.7.2 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/157
- Bump org.jetbrains.kotlin.jvm from 2.2.0 to 2.2.10 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/156
- Bump actions/setup-java from 4 to 5 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/159
- Bump com.fasterxml.jackson.core:jackson-databind from 2.19.2 to 2.20.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/161
- Bump com.fasterxml.jackson.dataformat:jackson-dataformat-yaml from 2.19.2 to 2.20.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/160
- Bump org.jetbrains.intellij.platform from 2.7.2 to 2.8.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/163
- Bump org.jetbrains.intellij.platform from 2.8.0 to 2.9.0 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/164
- Bump org.jetbrains.kotlin.jvm from 2.2.10 to 2.2.20 by @dependabot[bot] in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/167

## [0.0.11] - 2025-06-18

- Don't fail when trying to list the devworkspaces in the namespace that the user is not allowed to read by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/134

## [0.0.10] - 2025-05-16

- Changelog update - `v0.0.9` by @github-actions in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/119
- Bump org.jetbrains.qodana from 2024.3.4 to 2025.1.1 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/122
- Bump JetBrains/qodana-action from 2024.3 to 2025.1 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/121
- Support Gateway 2025.* by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/126
- Support the UBI9-based user containers by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/125
- Bump org.jetbrains.intellij.platform from 2.5.0 to 2.6.0 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/124
- Bump org.jetbrains.kotlin.jvm from 2.1.20 to 2.1.21 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/123
- Declare compatibility against GW 2025.2 by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/127

## [0.0.9] - 2025-04-24

- Bump org.jetbrains.intellij.platform from 2.2.1 to 2.3.0 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/110
- Bump org.jetbrains.kotlin.jvm from 2.1.10 to 2.1.20 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/114
- Bump org.jetbrains.intellij.platform from 2.3.0 to 2.5.0 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/115
- Bump org.gradle.toolchains.foojay-resolver-convention from 0.9.0 to 0.10.0 by @dependabot in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/117
- Gateway 2025.1 support  by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/118

## [0.0.8] - 2025-03-09

- Update to `io.kubernetes:client-java:23` by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/111

## [0.0.7] - 2025-01-28

- Migrated to IntelliJ Gradle Plugin 2.0 to support Gateway 2024.3 by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/100

## [0.0.6] - 2024-10-15

- Closing the Jet Brains IDE window should stop the related Gateway process by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/85

## [0.0.5] - 2024-08-16

- Support Gateway 2024.2

## [0.0.4] - 2024-07-16

- Show namespace name when there are DevWorkspaces from multiple OpenShift projects by @azatsarynnyy in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/67

## [0.0.3] - 2024-04-25

- Added the plugin icon shown on the Marketplace page.

## [0.0.2] - 2024-04-23

- feat: Gateway plugin should remember the connection session to OpenSh… by @tolusha in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/33
- chore: UI improvements by @tolusha in https://github.com/redhat-developer/devspaces-gateway-plugin/pull/37

## [0.0.1] - 2024-03-04

- Connecting to a running DevWorkspace from the Dashboard in one click
- Connecting to a DevWorkspace from the Gateway window
- Stopping DevWorkspace after closing the Jet Brains Client
- @azatsarynnyy
- @tolusha

[Unreleased]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.22...HEAD
[0.0.22]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.21...0.0.22
[0.0.21]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.20...0.0.21
[0.0.20]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.19...0.0.20
[0.0.19]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.18...0.0.19
[0.0.18]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.17...0.0.18
[0.0.17]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.16...0.0.17
[0.0.16]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.15...0.0.16
[0.0.15]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.14...0.0.15
[0.0.14]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.13...0.0.14
[0.0.13]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.12...0.0.13
[0.0.12]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.11...0.0.12
[0.0.11]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.10...0.0.11
[0.0.10]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.9...0.0.10
[0.0.9]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.8...0.0.9
[0.0.8]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.7...0.0.8
[0.0.7]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.6...0.0.7
[0.0.6]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.5...0.0.6
[0.0.5]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.4...0.0.5
[0.0.4]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.3...0.0.4
[0.0.3]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.2...0.0.3
[0.0.2]: https://github.com/redhat-developer/devspaces-gateway-plugin/compare/0.0.1...0.0.2
[0.0.1]: https://github.com/redhat-developer/devspaces-gateway-plugin/commits/0.0.1
