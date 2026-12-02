# OpenShift Dev Spaces Gateway Plugin

[![Build](https://github.com/redhat-developer/devspaces-gateway-plugin/workflows/Build/badge.svg)](https://github.com/redhat-developer/devspaces-gateway-plugin/actions/workflows/build.yml)
[![Version](https://img.shields.io/jetbrains/plugin/v/com.redhat.devtools.gateway.svg)](https://plugins.jetbrains.com/plugin/24234-openshift-dev-spaces)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/com.redhat.devtools.gateway.svg)](https://plugins.jetbrains.com/plugin/24234-openshift-dev-spaces)

<!-- Plugin description -->
<!-- This specific section is a source for the [plugin.xml](/src/main/resources/META-INF/plugin.xml) file which will be extracted by the [Gradle](/build.gradle.kts) during the build process. -->
Plugin for JetBrains Gateway enables local desktop development experience with the IntelliJ IDEs connected to OpenShift Dev Spaces.
<!-- Plugin description end -->

![image](https://github.com/user-attachments/assets/0fd641e6-880a-44af-8f64-581d81f03276)

## Usage
The plugin adds a **Dev Spaces** connector to the JetBrains Gateway.

1. Open the Gateway and select the **Dev Spaces** connector.
2. Enter the Dev Spaces server URL and authenticate (Token, OpenShift OAuth, client certificate, or username/password).
3. Select a running DevWorkspace and connect.

The IDE runs on the local desktop while the workspace IDE server connects over a port-forwarded tunnel.

A `jetbrains-gateway://connect` link with the workspace's `dwNamespace` and `dwName` parameters connects directly, skipping the wizard:

```console
jetbrains-gateway://connect#type=devspaces&dwNamespace=john-che&dwName=my-ws
```

## Feedback
We love to hear from users and developers.

You can ask questions, report bugs, and request features using [GitHub issues](https://github.com/eclipse/che/issues) in the Eclipse Che main repository.

## Development
- To test the plugin quickly against the Gateway instance bundled with the plugin, run:

```console
./gradlew runIde
```

- To skip opening the Gateway main window and connect to an already running workspace with the IDEA dev server:

```console
./gradlew runIde --args="jetbrains-gateway://connect#type=devspaces&dwNamespace=john-che&dwName=my-ws"
```

with replacing your DevWorkspace's namespace and name in `dwNamespace` and `dwName` parameters.

### Building
1. Run:

```console
./gradlew clean buildPlugin
```

2. Find the built plugin in the `build/distributions` folder.

### Installation
In the Gateway, click the gear button <kbd>⚙️</kbd>, and choose `Manage Providers` to open the `Plugins` window.

There're a couple of options to install the plugin:

- Search for "OpenShift Dev Spaces".
- Click the gear button <kbd>⚙️</kbd> and choose `Install Plugin from Disk...`. Then,
  - choose the built plugin (zip) located at the `build/distributions` folder, or
  - download the plugin from the [latest release](https://github.com/redhat-developer/devspaces-gateway-plugin/releases/latest)

### Linting
```console
./gradlew detekt         # all Kotlin sources
./gradlew detektBranch   # only files changed on the current branch vs. main
```

`detekt` reports pre-existing violations in unchanged code; `detektBranch` limits findings to the current changes. Reports are written to `build/reports/detekt/`.

### AI Code Review (OCR)

Code reviews run through [Open Code Review](https://github.com/spencermarx/open-code-review) (OCR). The skill files and configuration are committed in [`.ocr/`](./.ocr); only the CLI binary is installed locally:

```console
scripts/setup-ocr.sh
```

The script requires Node.js/npm and a bash shell (Git Bash or WSL on Windows), and installs the CLI version pinned by the committed `.ocr/` assets. It never replaces a different globally installed version; re-run with `--keep-installed` to accept the drift warning instead.

**Workflow** — run the review from the agent prompt as the final step after generating code, preferably in a fresh agent session:

1. Generate or change code with the AI coding agent.
2. Run `./gradlew detektBranch` and fix any findings.
3. Request the review from the agent prompt with `/ocr:review`.

```console
/ocr:review            # staged changes
/ocr:review HEAD~3     # last 3 commits
/ocr:review feature/x  # branch vs. main
```

4. Fix confirmed findings, re-run `./gradlew detektBranch`, and re-run `/ocr:review` only if the fixes changed logic.
5. Publish the review to the pull request with `/ocr:post`.

The default team runs one principal and one quality reviewer. Escalate for risky changes with `--team principal:2,security:1,testing:1`, and skip the discourse phase with `--quick` for small diffs.

Further commands:
- `/ocr:map` — generate a review map for large changesets
- `ocr doctor` — verify the installation

Reviews send the diff and any files the reviewers open to the model configured in the contributor's AI CLI. `/ocr:post` publishes the synthesized review as a PR comment.

After upgrading the CLI, run `ocr update`, then `./gen-agents-md.sh`, and commit both so `.ocr/` assets and `AGENTS.md` stay in sync.

### Code Health
Grades the files changed on the current branch with [Kimün](https://kimun.tools) (`km`) and fails below `A-`:

```console
python3 .agents/skills/kimun-branch/scripts/km_branch.py all   # macOS / Linux
py -3 .agents\skills\kimun-branch\scripts\km_branch.py all     # Windows
```

Only branch-changed files are scored — committed vs. `upstream/main`, staged, unstaged, and new files under `src/`. Duplication is compared against a baseline snapshot, so pre-existing repo debt does not fail the branch. Install steps for `km` are in [rules/kimun.md](./rules/kimun.md); coding agents run the same gate through the `kimun-branch` skill (see [AGENTS.md](./AGENTS.md)).

### IntelliJ Plugin Verifier
To check the plugin compatibility against the Gateway versions defined in the [gradle.properties](./gradle.properties) file.

```console
./gradlew runPluginVerifier
```

### Run in a specific IDE
The plugin is compiled against the oldest supported platform (`platformVersion` in [gradle.properties](./gradle.properties)). To run it in another IDE — for example to test it in a newer IntelliJ IDEA — pass the version to the `runIdeIdea` task; the compile target stays untouched:

```console
./gradlew runIdeIdea -PideaRunVersion=2026.3
```

### Troubleshooting
1. To check the state of the port forwarding:
```console
sudo lsof -i -P | grep LISTEN | grep 5990
```

2. The Gateway application and the Dev Spaces plugin logs are stored in
`/Users/<USER_NAME>/Library/Logs/JetBrains/JetBrainsGateway<VERSION>/idea.log`

3. Port-forward transport (Java WebSocket):
   - On connect, logs should include:
     `Starting port forward on local port … (transport=java-websocket, copyBuffer=65536, dispatcher=devspaces-port-forward)`
   - If the UI feels sluggish or you see “IntelliJ IDEA has encountered a slowdown”, collect:
     - Gateway/IDEA logs (`…/Library/Logs/JetBrains/JetBrainsGateway*/idea.log` or IDEA equivalent)
     - Any `PerformanceWatcherImpl` / `Dispatchers.IO` / thread-dump lines
     - Whether the banner appears during idle editing vs only while `Analyzing...`


## Release
- Find a draft release on the [Releases](https://github.com/redhat-developer/devspaces-gateway-plugin/releases) page. The draft is created and updated automatically on each push to the `main` branch.
- Edit the draft:
  - Click the `Generate release notes` button and edit the release notes if needed
  - Click the `Publish release` button. The [Release](https://github.com/redhat-developer/devspaces-gateway-plugin/blob/main/.github/workflows/release.yml) Workflow will attach the built plugin artifact to the published release.
- Upload the plugin artifact to [JetBrains Marketplace](https://plugins.jetbrains.com/plugin/24234-openshift-dev-spaces/edit).
- Find the [`Changelog update - v0.0.x` PR](https://github.com/redhat-developer/devspaces-gateway-plugin/pulls), created automatically by the [Release](https://github.com/redhat-developer/devspaces-gateway-plugin/blob/main/.github/workflows/release.yml) Workflow, and merge it. Note that currently, it requires closing and reopening the PR to trigger the PR checks. As, due to some issue, they are hanging in a waiting state forever.
- Bump the `pluginVersion` in the [gradle.properties](https://github.com/redhat-developer/devspaces-gateway-plugin/blob/main/gradle.properties) file.

---
Plugin based on the [IntelliJ Platform Plugin Template][template].

[template]: https://github.com/JetBrains/intellij-platform-plugin-template
[docs:plugin-description]: https://plugins.jetbrains.com/docs/intellij/plugin-user-experience.html#plugin-description-and-presentation
