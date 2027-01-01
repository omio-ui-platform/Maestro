> [!TIP]
> Great things happen when testers connect — [Join the Maestro Community](https://maestrodev.typeform.com/to/FelIEe8A)


<p align="center">
  <a href="https://www.maestro.dev">
    <img width="1200" alt="Maestro logo" src="https://github.com/mobile-dev-inc/Maestro/blob/main/assets/banne_logo.png" />
  </a>
</p>


**Maestro** is an open-source framework that makes UI and end-to-end testing for Android, iOS, and web apps simple and fast.

Hand-write your first YAML flow with the CLI in under 5 minutes, build flows visually in Maestro Studio, or add **Maestro MCP** to your coding agent for agentic UI testing.

Flows run on any emulator, simulator, browser, or physical Android device. Physical iOS devices are not yet supported.

<p align="center">
  <img src="assets/twitch2-small.gif" alt="A Maestro flow in plain YAML running on the Twitch Android app in an emulator" width="760" />
</p>

&nbsp;

## Table of Contents

- [Why Maestro?](#why-maestro)
- [Getting Started](#getting-started)
- [Maestro MCP – Agentic UI Testing](#maestro-mcp--agentic-ui-testing)
- [Maestro Studio – Test IDE](#maestro-studio--test-ide)
- [Maestro Cloud – Parallel Execution & Scalability](#maestro-cloud--parallel-execution--scalability)
- [Resources & Community](#resources--community)
- [Contributing](#contributing)
- [Fork Changelog](#fork-changelog)

&nbsp;

## Why Maestro?

Maestro is built on learnings from its predecessors (Appium, Espresso, UIAutomator, XCTest, Selenium, Playwright), plus 3 decisions made early: drive the app through the platform's accessibility layer, install as a single binary with no drivers or SDK, and keep every test a flat list of YAML commands.

- **Human-readable YAML flows** – express interactions as commands like `launchApp`, `tapOn`, and `assertVisible`.
- **Built for coding agents** – the Maestro MCP server ships inside the Maestro CLI (`maestro mcp`, nothing else to install). Claude Code, Cursor, Codex, Grok Build, or any MCP client can control your app on a live device: inspect the screen, tap, scroll, assert, and check its own work while it builds. Ask for a flow when you want a repeatable test — that's agentic UI testing.
- **Framework agnostic** – React Native, Flutter, native iOS and Android, Ionic, and hybrid apps all use the same commands. Meta uses Maestro to test React Native itself, and Expo supports Maestro as its preferred E2E testing platform.
- **Cross-platform coverage** – one flow syntax for Android, iOS, and web, on emulators, simulators, browsers, and physical Android devices.
- **Resilience & smart waiting** – built-in flakiness tolerance and automatic waiting handle dynamic UIs without manual `sleep()` calls.
- **Fast iteration & simple install** – one install line, no drivers, no SDK, no dependencies; flows are interpreted, so there's no compilation step. First test in 5 minutes.

**Simple Example:**
```
# flow_contacts_android.yaml

appId: com.android.contacts
---
- launchApp
- tapOn: "Create new contact"
- tapOn: "First Name"
- inputText: "John"
- tapOn: "Last Name"
- inputText: "Snow"
- tapOn: "Save"
```

&nbsp;

## Getting Started

Maestro requires Java 17 or higher to be installed on your system. You can verify your Java version by running:

```
java -version
```

Installing the CLI:

Run the following command to install Maestro on macOS, Linux or Windows (WSL):

```
curl -fsSL "https://get.maestro.mobile.dev" | bash
```

The links below will guide you through the next steps.

- [Installing Maestro](https://docs.maestro.dev/maestro-cli/how-to-install-maestro-cli) (includes regular Windows installation)
- [Add Maestro MCP to your coding agent](https://docs.maestro.dev/get-started/maestro-mcp)
- [Run your first test with the Maestro CLI](https://docs.maestro.dev/maestro-cli/run-your-first-test-with-the-maestro-cli) (or just ask your agent to do it for you)

&nbsp;

## Maestro MCP – Agentic UI Testing

<img src="assets/maestro-mcp-demo.gif" alt="A coding agent checking its work on an Android emulator through Maestro MCP, with every command shown live in the Maestro Viewer" />

Maestro MCP ships inside the Maestro CLI and works with Claude Code, Cursor, Codex, Gemini CLI, Copilot, Grok Build, or any MCP client. It gives your agent a live device (an emulator, simulator, or physical Android device), and Maestro Viewer embeds that device inside your coding agent, showing every MCP command as it runs.

With Maestro MCP, your agent can control the app directly: inspect the screen, tap, scroll, and assert. While it builds or changes a feature, it checks its own work on the device.

Your agent can also write tests. Ask for an end-to-end flow and it writes plain YAML, runs it until it passes, and the flow stays in your repo as a deterministic test for CI.

Setup for each coding agent is in the [Maestro MCP docs](https://docs.maestro.dev/get-started/maestro-mcp).

&nbsp;

## Maestro Studio – Test IDE

**Maestro Studio Desktop** is a lightweight IDE that lets you design and execute tests visually — no terminal needed. It is also free, even though Studio is not an open-source project. So you won't find the Maestro Studio code here.

- **Simple setup** – just download the native app for macOS, Windows, or Linux.
- **Visual flow builder & inspector** – record interactions, inspect elements, and build flows visually.

[Download Maestro Studio](https://maestro.dev/?utm_source=github-readme#maestro-studio)

&nbsp;

## [Maestro Cloud](https://maestro.dev/cloud?utm_source=github-readme) – Parallel Execution & Scalability

When your test suite grows, run hundreds of tests in parallel on dedicated infrastructure, cutting execution times by up to 90%. Includes built-in notifications, deterministic environments, and complete debugging tools.

Pricing for Maestro Cloud is completely transparent and can be found on the [pricing page](https://maestro.dev/pricing?utm_source=github-readme).

👉 [Start your free 7-day trial](https://maestro.dev/cloud?utm_source=github-readme)

&nbsp;

## Resources & Community

- 💬 [Join the Slack Community](https://slack.maestro.dev)
- 📘 [Documentation](https://docs.maestro.dev)
- 📰 [Blog](https://maestro.dev/blog?utm_source=github-readme)
- 🐦 [Follow us on X](https://twitter.com/maestro__dev)
- ⏯️ [Check out our YouTube channel](https://www.youtube.com/@mobile-dev)

&nbsp;

## Contributing

Maestro is open-source under the Apache 2.0 license — contributions are welcome!

- Check [good first issues](https://github.com/mobile-dev-inc/maestro/issues?q=is%3Aopen+is%3Aissue+label%3A%22good+first+issue%22)
- Read the [Contribution Guide](https://github.com/mobile-dev-inc/Maestro/blob/main/CONTRIBUTING.md)
- Found a bug or want a feature? See [how to open a good issue](https://github.com/mobile-dev-inc/Maestro/blob/main/docs/issues.md)
- Fork, create a branch, and open a Pull Request.

If you find Maestro useful, ⭐ star the repository to support the project.



---

## Fork Changelog

This fork contains modifications from the upstream [mobile-dev-inc/Maestro](https://github.com/mobile-dev-inc/Maestro) repository.

### Added

#### Web runs pin Chrome 155; `--browser`

Web runs now start Chrome 155, the version the fork's DevTools bindings (`selenium-devtools-v155`)
and web recording are built and checked against. Upstream starts whatever Chrome the machine has, so
a Chrome update could break recording or the DOM script without warning. When the installed Chrome is
another version, Selenium Manager downloads Chrome for Testing 155 into its cache (`~/.cache/selenium`,
or `SE_CACHE_PATH`) on first use. If Chrome can't start at 155, or starts at another version, the run
stops with a message naming both.

`--browser chrome|firefox|safari` picks the browser for web flows. `chrome` is the default;
`firefox` and `safari` stop with "not supported yet" until they land.

**PRs:** #46 (UP-6877)

---

#### Web phone mode (`--phone`) and exact page size

`maestro test -p web --phone` emulates an iPhone: 390×844, iPhone Safari user agent, touch and
3× pixel ratio, headless and headed. `--screen-size` changes the phone size.

`--screen-size WxH` now sets the page itself to exactly that size, headless and headed, through
Chrome's device emulation. Upstream sets the window size, and only when headless, so the browser's
own toolbar takes part of the height (a 1440×900 window gives a 1440×757 page) and Chrome won't go
below about 500 px wide. Runs without either option are unchanged.

Tabs the page opens itself (for example a `target="_blank"` link) are emulated too. Chrome holds
each new tab until the driver has applied the emulation, so the tab loads once, as the emulated
device, and is never reloaded (a form posted into a new tab is sent once).

```sh
maestro test -p web --phone flow.yaml                    # mobile web
maestro test -p web --screen-size 1440x900 flow.yaml     # desktop web, page exactly 1440×900
```

**PRs:** #44 (UP-6875)

#### Agentic review of pull requests

PRs labelled `in-review` get an automated review from the Reconciled Agentic Review GitHub App,
configured in `review-configs/` (see its README) with `.github/CODEOWNERS` naming the owning
team. The review uses a rubric written for this fork: Maestro's architecture rules, the CLI output
and env vars the CI pipeline reads, driver parity, recording rules, and keeping fork customizations
intact through upstream syncs. A PR that changes what the fork does without a Fork Changelog entry
gets a critical finding. Reviews of PRs from the team are posted to the team's private Slack
channel; reviews of other PRs go to its public channel.

**PRs:** #38, #39, #40, #41, #42

#### PDF fixtures with `addMedia`

`addMedia` accepts PDF files as well as images and videos. Android copies PDFs into
public Downloads; iOS simulators copy them into the Files app's local storage
(**On My iPhone**). The local Files provider must be available. Filenames are preserved,
and importing the same PDF name again replaces the existing file.

```yaml
- addMedia:
    - ./fixtures/ticket.pdf
```

Image/video imports retain their existing gallery behavior. Extensions are matched
case-insensitively. Missing local files fail before iOS device interaction; simulator
metadata warnings are kept separate from the structured output, and temporary metadata
and diagnostic files are removed after success or failure. PDF import on physical iOS
devices is not supported by this simulator implementation.

**PRs:** #36

#### Video Recording & GCS Upload

Screen recording during test execution with automatic upload to Google Cloud Storage for failed tests.

- Records only on the **last retry attempt** (no point recording tests that will be retried)
- Uploads only **failed test** recordings (passed tests don't need recordings)
- `RECORD_ON_FINDINGS=true` opts a job out of both of those rules, because they assume a run worth
  watching is a run that failed. That is false for the localization suite, whose flows report
  untranslated strings *without* failing, so its interesting runs all pass. With it set: record
  every attempt, and keep the file when the flow either PASSED with AI findings or FAILED on its last
  attempt; discard otherwise. A failed attempt with findings that will be retried is discarded like
  any other non-final failure, since the retry records its own video. `hasFindings` is derived from the flow's own `FlowAIOutput`, not
  configured. Unset -- every other job -- both conditions are exactly as above, so this cannot
  change another suite's behaviour.
- `-e RECORD_ALL=true` records every attempt of every flow and uploads each video, passing or failing.
  goeuro/app sets it for its web runs, whose reports link a recording for every flow and attempt.
  Unset, nothing changes (#48)
- Each recording is written to a file of its own in the system temp folder, deleted when the flow ends.
  It used to be named after the flow, in `<test-output-dir>/recordings` when that option was set, so two
  Maestro processes running the same flow at once on one machine, such as desktop and mobile web,
  overwrote each other's video (#49)
- A failed attempt that will be retried discards its video, since the retry records its own (#31)
- Uses `gcloud` CLI for upload (simpler auth than Java SDK), with a 120s timeout that ends a stalled
  upload instead of hanging the shard (#32)
- Object path: `[{JOB_NAME}/]{buildNumber}/{attemptNumber}-{flowName}.mp4`, e.g.
  `e2e/android-stable/12345/6-login_flow.mp4`. `JOB_NAME` comes from `-e` or the process env (Jenkins
  sets it), so two jobs that share a build number no longer overwrite each other's videos (#24)
- Requires `BUILD_NAME`, `BUILD_NUMBER`, `DEVICE_NAME` env vars to be set (prevents accidental local recording)
- `GCS_BUCKET` passed with `-e` takes precedence over `--gcs-bucket` and the process env (#32)
- A flow whose video is wanted (above) always prints exactly one line the pipeline can read:
  `[RECORDING] <flow> <url>`, or `[RECORDING-MISSING] <flow> <reason>` where the reason is
  `no-bucket`, `not-recorded`, `error (...)`, `empty-recording` or `upload-failed`. Empty recordings
  are not uploaded (#32)
- Local recordings are deleted after upload
- New CLI flags: `--no-record`, `--gcs-bucket`, `--attempt-number`, `--max-retries`

**Commits:**
- `770ee79a` feat: add video recording functionality and upload to cloud
- `cd8196e8` new recording implementation
- `c9784dc8` add log value and temp output directory
- `477edc06` change naming of file
- `5f92d63c` remove dump recordings
- `fe778970` using gcloud cli to upload instead of java sdk
- `fc38ebcc` use env variables for some parameters instead of system variables
- `196d536f` read max retry and attemp number from -e flags instead of system.env()
- `8557b850` disable recording by default on local when env variables are not explicitly provided

**PRs:** #24, #30, #31, #32, #48, #49

#### Localization testing (`assertLanguageWithAI`, `setDeviceLocale`)

Runs the same flow in every supported language and fails when a screen is not fully translated.

`assertLanguageWithAI` asks a model whether every user-visible string on the screen is in the
expected language. Upstream's `assertNoDefectsWithAI` has a "localization" category, but it is
defined as *inconsistent* language mixing, so a screen left entirely in English passes it -- which is
the usual way a missing translation looks. This command is told which language to expect, so it
catches that.

- `language` accepts an ISO 639-1 code (`de`), a code with a region in either separator (`de_DE`,
  `pt-BR`), a script-qualified tag (`zh-Hans`), or an English name (`German`). Validated at
  execution, so `language: ${RUN_LOCALE}` works.
- `ignore` silences strings that are untranslated by design -- station names, carriers, the brand.
  An entry is an exact case-insensitive match, or a full-match regex when written `/.../`. Enforced
  in code after the model answers, not just asked for in the prompt.
- **Non-blocking on findings, blocking when the check cannot run.** Untranslated strings are
  reported -- AI artifact, screenshot, `outputVariable`, command metadata -- and the command
  COMPLETES. A missing or rejected API key, a timeout or an unparseable reply still fails it.
  That split is deliberate: a caller can then tell "this screen has gaps" from "this screen was
  never checked", and the second must never be reported as clean. It also means a findings-only
  result no longer triggers a pipeline retry, which used to repeat a whole flow to re-discover a
  string that cannot change between attempts.
- Sends the screenshot plus the exact on-screen strings, taken from the view hierarchy. Resource ids,
  bounds and class names are deliberately excluded -- they are English developer identifiers and a
  language check shown them reports the app's own ids as untranslated.
- Findings are reported under their own `untranslated` category, so they are distinguishable from
  `assertNoDefectsWithAI` findings in the AI report.
- The summary is one line and names the offending strings
  (`Not fully in German [de-DE] - 2 untranslated: "Sign in", "Best deals"`), capped at three with
  `+N more`, logged at INFO. It stays one paren-free line because it used to be a failure message
  printed inline as ` (<message>)` on the result line, which CI tooling greps -- a newline or a
  parenthesis truncates such a grep. The full per-string reasoning goes to the command metadata and
  the AI report.
- Needs an OpenAI model (`MAESTRO_CLI_AI_MODEL=gpt-*`); it fails fast on other providers, because
  structured JSON output is not implemented for them and a lenient parse would report "no
  violations" for a reply that was never checked.
- `MAESTRO_CLI_AI_IMAGE_DETAIL` overrides the image detail sent with the call (default `high`).
- `outputVariable` receives the screen's offending strings, comma-separated, so a multi-screen walk
  can accumulate everything it found. It is set on a clean screen too (to the empty string), which
  is what lets a caller tell a checked-and-clean screen from one where the check never ran.
- The model returns a per-string `isViolation` verdict and entries marked false are discarded.
  Models populate a `violations` array as "strings I examined", not "strings that are wrong" -- real
  runs reported `Paris` reasoning *"the German equivalent is spelled the same, so this is not a
  violation"*, and `Booking.com` reasoning *"this is a brand name"*. The judgement was right both
  times; only the output contract was wrong, and asking more firmly in the prompt does not fix that.
- The visible-text extractor scrubs developer identifiers **per token**, not per string. iOS
  aggregates a subtree's accessibility labels into one label on the container, so ids arrive as
  words inside a sentence and whole-string matching missed them.

Reporting, for CI tooling that has to group findings by screen:

- `SingleScreenFlowAIOutput` carries a `screen` field -- the producing command's `description()`,
  i.e. its `label`. Without it every entry in `ai-(<flow>).json` is an anonymous
  `(screenshot, defects)` pair, so a flow that walks 12 screens cannot say which of them is
  untranslated. The HTML AI report names it on each screen card too.
- `Defect` carries `offendingText`: the exact string, verbatim. `reasoning` is prose written for a
  human and its wording is ours to change, so nothing machine-readable should be recovered by
  parsing it.

`setDeviceLocale` puts the device into a language so one flow file can serve every locale:

```yaml
onFlowComplete:
  - setDeviceLocale: en-US        # put a shared device back
---
- setDeviceLocale: ${DEVICE_LOCALE}
- clearState
- launchApp                        # an app reads its language at launch
- assertLanguageWithAI: ${RUN_LOCALE}
```

- Android applies it live through the existing driver broadcast. iOS writes the simulator's
  `AppleLanguages`/`AppleLocale` and does **not** restart it, so the XCTest session survives; the
  value is read back to confirm the runtime actually accepted the language.
- Physical iOS devices and web fail with a clear message; neither has a supported mechanism.
- Validated by ISO shape rather than against `IosLocale`'s curated enum, which covers only 27 of the
  33 languages the app ships (`bg`, `da`, `hr`, `km`, `ca` and `pt-PT` are absent from it) -- enum
  gaps would otherwise look like bad input.
- The change outlives the flow, so restore it in `onFlowComplete` on a shared device.

**PRs:** #28, #29, #30, #33, #35

**Commits:**
- `2d5736be` feat(assert-language): report every gap in a walk, attributed per screen

#### AI-Powered Commands

**`assertVisual` command** - Visual regression testing against baseline images:
- Uses `image-comparison` library for pixel comparison
- Stores baselines in `.maestro/visual_regression/`
- Creates baseline automatically if missing
- Configurable threshold (default 95%)
- Failed comparisons saved to `.maestro/failed_visual_regression/`
- On a mismatch, the expected, diff and actual images are also joined side by side into
  `failed_visual_regression.png` in the working directory (`ImageConcatenate` in `maestro-utils`)

**`extractPointWithAI` command** - AI extracts UI element coordinates from text description:
- Returns percentage-based coordinates (e.g., "10%,20%")
- Uses OpenAI for image analysis
- `passes` (default 1) adds refinement passes: the model also sees the view hierarchy, then
  re-locates the element in a cropped, zoomed region and validates the result. A pass that fails
  falls back to the best result so far

**`extractComponentWithAI` command** - finds a UI component on screen from a reference image (for
example a Storybook snapshot) and writes its centre as `x%,y%` to `outputVariable` (default
`aiOutput`), for use with `tapOn`:

```yaml
- extractComponentWithAI:
    image: packages/<package>/storybook/button.png
    outputVariable: buttonPoint
- tapOn:
    point: ${buttonPoint}
```

A relative `image` path is resolved from the checkout root (the nearest ancestor of the flow that
holds a `packages/` directory) when the file is there, otherwise next to the flow.

**`conditionsMetWithAI` condition** - `when: { conditionsMetWithAI: "<statement>" }` (and the other
places a condition is accepted) takes a screenshot and asks the model whether the statement holds.

**Commits:**
- `b8f7bf73` feat: assert visual
- `a93d637c` feat: add extractPoint command
- `83648615` Create OpenAIClient.kt
- `39fc1cc1` Update OpenAIClient.kt
- `ecfae1c3` Update OpenAIClient.kt
- `875474f3` Update OpenAIClient.kt
- `4967ee66` Update Prediction.kt
- `90174dd0` Update ApiClient.kt
- `6f651983` Update DemoApp.kt
- `7d67716d` Update Orchestra.kt
- `7099f2db` fix: ai assertion
- `d00c1817` feat: add image concatenation (also drops the unused `groupdocs-merger` dependency)
- `ee21edff` feat: add image concatenation
- `9aa7a507` Add multi-pass AI extraction with view hierarchy context and configurable passes
- `5e81469a` make default passes 1 instead of 3
- `20665a8f` Add extractComponentWithAI command for image-based UI element location
- `e6298f4f` Resolve image path using APP_ROOT env var and pass raw path from YAML
- `e11002f2` Resolve component image path from app root derived from flow file path
- `e643bab4` feat: introduce condition met with ai

#### Shared flow aliases (`app/<package>/...`)

`runFlow` and `runScript` accept a monorepo alias,
`app/<package>/<flows|scripts>/<rest>`, which resolves to
`<checkout>/packages/<package>/maestro/shared/<flows|scripts>/<rest>`. The checkout is the nearest
ancestor of the referencing flow that holds a `packages/` directory, so it works whatever the
checkout is called, including git worktrees. Resolution never continues into an enclosing checkout:
a worktree missing the shared file gets an error rather than silently running the outer checkout's
copy. Implemented in `SharedFlowResolver`; `extractComponentWithAI` images use the same checkout root.

**PRs:** #25

**Commits:**
- `3f74d770` feat: add image concatenation (first version of the alias, resolved by splitting the path at `/app/`)

#### `sleep` command

Pauses the flow for a fixed time and does nothing else: no view-hierarchy query, no device call. It
replaces the habit of tapping on text that doesn't exist to force a wait, which fetches and scans
the whole hierarchy every time.

```yaml
- sleep                 # 4 seconds
- sleep:
    seconds: 2
    label: Wait for the banner
```

**PRs:** #20

**Commits:**
- `a251a290` feat(commands): support bare `- sleep` (default 4s)

#### CLI Enhancements

- Flow execution logging with start time and duration
- `--driver-port` flag for specifying driver port
- Device resolver adjustments for test restructuring
- `launchApp` launch arguments are printed inside the command's boxed description

**Commits:**
- `515ab64e` print when flow starts execution and duration of execution
- `d1b67af4` feat: add driver port
- `68967a3f` feat: adjustments to the resolvers to help restructuring of maestro tests
- `b67d43f6` feat: better logging

#### Command Interface

- Added `yamlString()` method to `Command` interface (all commands must implement)
- `retry`'s `yamlString()` includes `maxRetries`, and a flow's `config.env` is passed through

**Commits:**
- `f7de5fbb` add missing yamlString function
- `e8e97883` add method needed for implementing the interface
- `abd2ab97` feat: add image concatenation (`yamlString()` for every command)
- `0cb22956` feat: maxRetries

---

#### Web reads open shadow roots

On web, the hierarchy now includes elements inside open shadow roots, nested ones too, so text and
`id:` selectors reach them. Consent banners and other web components render there, and upstream
never looked inside, so their buttons could not be found. Closed shadow roots stay out of reach:
the page gives scripts no handle to them.

**PRs:** #45 (UP-6875)

---

### Changed

#### Build & Infrastructure

- Java target version: **1.8 → 17** (all modules)
- Gradle wrapper: **7.6.4 → 8.9**
- `grpc` in the version catalog raised from 1.50.2 to 1.59.1, so `grpc-okhttp` and `grpc-netty` match
  the `grpc-core` that the Google Cloud Storage dependencies already pull in (#11)
- The `kotlin-reflect`/`kotlin-stdlib` family is forced to 2.3.10. A dependency pinned
  `kotlin-reflect` to 1.9.20, which can't read 2.x metadata, so Jackson silently failed to bind
  reserved-word YAML keys and every flow using `repeat: { while: { true: ... } }` failed with
  "Parsing Failed" (#15)
- `maestro-client`'s `processResources` and `sourcesJar` depend on the `maestro-android` tasks that
  copy the driver APKs into its resources, which Gradle 8.13 requires (#23)
- The iOS driver build fails loudly: `set -euo pipefail` in the build script, the repo root is
  checked by a marker file instead of the directory name, and `buildIosDriver` fails when the
  simulator `.xctestrun` is missing instead of shipping an empty driver (#12)
- CI: the fork's own Jenkins PR build, `pr_checker` (assembles the project and packages the CLI,
  reported as `ci/jenkins`). `update-drivers.yaml` runs only in `mobile-dev-inc/Maestro`, since it
  needs upstream's bot secrets (#10)

**Commits:**
- `ef093253` feat: bump java from 1.8 to 17
- `a451de2b` update gradle version
- `82719a3a` feat: add pr checker
- `da13f2ad` feat: trigger pr checks
- `72b23515` updating and building in the hope of the change being reflected upstream (regenerated Gradle wrapper and Android driver APK)

**PRs:** #10, #11, #12, #15, #23

#### iOS driver minimum: iOS 14 → 15

Xcode 27 (iOS Simulator SDK 27.0) supports deployment targets 15.0 to 27.0 only, so the iOS driver
build failed on the Jenkins machine once it was upgraded (`maestro-pr-check` #79). The driver's
Xcode targets and the `MaestroDriverLib` package now require iOS 15. Upstream still declares 14.0,
so expect a conflict on this line in an upstream sync until upstream bumps it too.

**PRs:** #35

#### Cloud API

- Removed Maestro Cloud API key requirement for AI predictions
- `Prediction.kt` now only uses OpenAI client (removed cloud API fallback)
- `CloudAIPredictionEngine` no longer requires `apiKey` parameter

**Commits:**
- `2e565d8e` feat: remove cloud key requirements
- `b42f389e` fix: removing maestro api-key requirment after syncing with upstream
- `3e5e2d05` remove api key from cloud api prediction
- `f2f5c1bc` remove duplicate declaration

#### Sharding

- Port selection now starts from provided `driverPort` and picks from a range
- Prevents port conflicts when running multiple sharded tests

**Commits:**
- `3b84c0ca` fix: moving shards to pick from different ports after defining a starting port

#### SwipeCommand

- Parameters changed from `startPoint: Point?`/`endPoint: Point?` to `start: String?`/`end: String?`

#### Web `id:` reads test IDs first

On web, `id:` now matches `data-e2e`, then `data-testid`, before the element's DOM `id`,
`aria-label`, `name`, `title` and `for`. Elements that carry only `data-e2e` are now in the
hierarchy too. Upstream reads `data-testid` last and `data-e2e` not at all, so an aria-label
used to win over a test ID. Flutter's `flt-semantics-identifier` still comes first.

This changes which value every web element exposes as its id: a web flow that selected an element
by its DOM id or aria-label while that element also has a test ID must use the test ID instead.

**PRs:** #43 (UP-6876)

---

### Fixed

#### AI commands wait out OpenAI rate limits; a failed `extractPointWithAI` fails

A busy minute failed AI commands. OpenAI answers a key that has used up its tokens or requests for the
minute with 429 `rate_limit_exceeded`, and the client treated that like a refused key: it fell back
(or failed) at once. `extractPointWithAI` then swallowed the failure and gave the flow the middle of
the screen, which the next `tapOn point:` tapped as if the AI had found the element, opening whatever
was there. A flow that makes three AI calls within a few seconds hits this every time: each call
(screenshot plus view hierarchy) is about 54,000 tokens, against a 90,699 tokens-per-minute limit.

- **Rate limits are waited out on the same key.** On 429 `rate_limit_exceeded` the client waits as
  long as OpenAI asks (`retry-after-ms` or `retry-after`, else "try again in …" in the error, else
  5 s), plus 250 ms, then retries the same key: up to 3 times and 60 s in all. Only then does the
  request count as refused and go to the fallback key. Each wait is logged as a warning. Out of credit
  (`insufficient_quota`) and the other refusals still go to the fallback at once.
- **`temperature` is sent once per model.** A model that refuses it (`gpt-6-sol`) is remembered for
  the rest of the run, so later requests leave it out instead of each being sent twice.
- **`extractPointWithAI` and `extractComponentWithAI` fail when the AI request fails or its answer
  has no point,** with "The AI found no point, so there is nothing to tap: …", and are no longer
  optional by default:
  without a point the next tap has nothing to tap. `optional: true` still turns the failure into a
  warning. Refinement passes 2 and 3 still fall back to the earlier pass's point when they fail.
- **Flows without AI commands run without an AI key.** The Orchestra made its AI client up front and
  crashed with a `NullPointerException` when `MAESTRO_CLI_AI_KEY` was unset, even for flows with no
  AI command. The client is now made on first use, and an AI command without a key fails with
  "MAESTRO_CLI_AI_KEY is not set, so this flow's AI commands cannot run". `maestro-test`'s tests get
  a placeholder key, so its AI tests (which fake the model) run without a real one.

Covered by `maestro-ai`'s `OpenAIRateLimitTest` and `maestro-test`'s Case 161.

**PRs:** #50

#### Web typing goes to the focused field

On web, `inputText`, `eraseText` and `pressKey` now act on the field that has focus. Before, the
driver looked the field up again by its tag, classes and id and took the first match, so on a page
with two lookalike fields the text went into the first one, whichever was focused. Fields inside an
iframe still use the old lookup.

**PRs:** #47 (UP-6880)

#### Web recordings follow a new tab

When a page opens a new tab, the recording now continues in that tab, in the same video. Before, the
recorder stayed attached to the first tab, so the video froze on it while the flow went on.

**PRs:** #47 (UP-6880)

#### Web flows survive an iframe that disappears

When an iframe from another site is removed while Maestro reads the page, for example because a tap
opens the next page, the driver now leaves that iframe out and goes on. Before, the flow failed with
"null cannot be cast to non-null type kotlin.collections.Map".

**PRs:** #51 (UP-6880)

#### OpenAI requests work with reasoning models (`gpt-6-sol`)

Every AI command failed with HTTP 400 on `gpt-6-sol`, which rejects the deprecated `max_tokens` and
any `temperature` but its default. The OpenAI client now sends `max_completion_tokens`, and when a
model refuses `temperature` it retries once without it, so older models keep 0.2 and no list of
model names is needed. The OpenAI default model, used when `MAESTRO_CLI_AI_MODEL` is unset, is now
`gpt-6-sol` instead of `gpt-4.1`.

**Fallback key.** An optional second OpenAI key, `MAESTRO_CLI_AI_KEY_FALLBACK`, is tried once when
OpenAI refuses the first: 401, 403, 404 or 429 (bad key, no access to the model, model not found,
out of credit or rate limited). `MAESTRO_CLI_AI_MODEL_FALLBACK` sets the model to use with it, for a
key whose project lacks the first model; unset, the same model is used. Each fall-back is logged as
a warning, with the status and OpenAI's error code, never the key. Without a fallback key a refusal
fails the command as before. Covered by `maestro-ai`'s `OpenAIFallbackTest`.

**PRs:** #34

#### `assertLanguageWithAI`: judges the screenshot only

The command no longer sends the view hierarchy's strings to the model, only the screenshot. The
hierarchy carries text no user sees -- accessibility labels on logo buttons ("Apple", "Google"),
test ids leaked by web views -- and the prompt called those strings authoritative, so the model
reported them as untranslated copy. The prompt now limits the check to text readable in the
screenshot. Trade-off: an offender's spelling is the model's transcription, not the app's exact
string.

This replaces an earlier, narrower fix that only left web view subtrees out of the strings (its
`VisibleTextExtractor`, and `IOSDriver` tagging web views as `elementType=webView`, are removed).
That earlier fix was first pushed straight to `main` and reverted the same day, then landed through #33.

**PRs:** #33, #35

**Commits:**
- `f5dc8cab` and `5aa6576e`, the direct push; `713225be` and `5bf2c1ad`, its reverts

#### `clearState` also resets the iOS keychain

`clearState` reinstalls the app, which wipes its data container but not the keychain. Apps that keep
auth tokens there stayed logged in across tests. The simulator's keychain is now reset too, so
`clearState` gives a brand-new app.

**PRs:** #14

#### XCTest runner crashes mid-flow (iOS)

When the XCTest runner becomes unreachable, the driver restarts it and retries the call, within the
existing bounded restart limit, instead of failing the flow straight away (#22). If it still can't
reach it, it prints `MAESTRO_DEVICE_UNREACHABLE while processing <call>` to stderr before failing, so
the pipeline can treat it as an infrastructure failure and re-spawn (#21).

**PRs:** #21, #22

#### iOS driver log volume

The iOS driver logged every XCTest HTTP response body (the whole view hierarchy) at info level, about
580 MB of log per shard on CI and a measurable slowdown. Bodies are now logged at debug.

**PRs:** #13

#### Temp files and report screenshots

- `TempFileHandler` tracks its files in a `CopyOnWriteArrayList`, so files registered from several
  threads no longer cause a concurrent-modification failure (#1)
- `TestDebugReporter` no longer deletes a screenshot while it is still being read on close (#2)

**PRs:** #1, #2

#### View Hierarchy Failures (iOS)

Added retry logic for transient `kAXErrorInvalidUIElement` errors that occur when UI elements are deallocated during traversal.

- 5 retry attempts with 300ms delay between retries
- Retries on all errors (not just specific ones)

**Commits:**
- `5a976b67` fix: view hierarchy failure
- `2e374e48` fix: added more fixes to cover more instances of view heirarchy request failures

#### CI Job Stability

Limited XCTest runner restart attempts to prevent infinite loops that hang CI jobs.

- `MAX_RESTART_ATTEMPTS = 2`

**Commits:**
- `4493e1cf` fix: ci jobs hang up in CI jobs
- `bcd340b3` fix: ci jobs hang up in CI jobs

#### Shutdown Error Handling (iOS)

Graceful handling of "Unable to lookup in current state: Shutdown" and "No devices are booted" errors in `terminate()` and `uninstall()` methods.

**Commits:**
- `96c4d0a5` ignore unable to shutdown error since we already handle our own shutdown and no need to throw the error
- `737110dd` handle already shutdown error gracefully in unistall method
- `a1f1bf60` Revert "ignore unable to shutdown error..."
- `024f1fe0` Revert "Revert "ignore unable to shutdown error...""

#### Report Exception Handling

Wrapped `DebugLogStore.finalizeRun()` in try-catch to prevent exceptions during log cleanup from breaking test execution.

**Commits:**
- `262ccb86` fix: disable the exception firing on failure to handle reports

#### Import/Dependency Fixes

**Commits:**
- `91218ac5` fix imports
- `6b3be0ca` fix: imports
- `627d2cda` fix: import
- `99a1a974` fix: import
- `d6988ace` fix: dependency
- `deb2382b` fix: loadCommand deps
- `7182e9ee` fix: export
- `a43c2a38` fix: flow loading
- `f572e214` fix: lib versions
- `e56c7246` fix: lib versions
- `6eef246f` fix: implement member
- `2cf93337` fix: undo env changes
- `9ced3b06` fix: undo env changes
- `d534fd8c` fix: undo env changes
- `c882f346` fix: undo env changes

---

### Removed

- `assertScreenshot` command (replaced by `assertVisual`)
- `YamlAssertScreenshot.kt` YAML parser
- Cloud API fallback in `Prediction.kt`
- Maestro Cloud API key requirements
- PostHog analytics tracking (commented out)
- `maestro-studio/web/src/api/mocks.ts`

**Commits:**
- `769dec19` Delete maestro-studio/web/src/api/mocks.ts
- `d29cfba1` comment out unwanted changes

#### No longer present

- `maestro studio --flow <file> -e ...` loaded a flow into Studio's REPL (`abd2ab97`). It went away
  when the June 2026 sync (#8) brought in upstream's removal of the bundled Studio (mobile-dev-inc/Maestro#3299).
- Alternating between two AI providers, with speed and accuracy metrics in an HTML report
  (`c1b426c3`, `d8913238`), was reverted two days later (`2028fcb7`).

---

### Sync with Upstream

#### 2026-11: sync to upstream v2.12.1 (`39361daf`, #37)

Merged `upstream/main` (2.10.0 -> 2.12.1, 56 upstream commits since the September sync point). The September sync (`1570932a`) was a
squash commit, so git's recorded merge base was stale (`6213e61d`, May) and a plain merge reported 75 conflicts. The merge was computed
against the upstream commit that squash actually matched (`75e4a03d`), which left 14. Manual reconciliation:

- `CLAUDE.md`: upstream replaced it with a symlink to `AGENTS.md`; kept the fork's `CLAUDE.md` as a regular file and took upstream's `AGENTS.md`
- `Analytics.kt`: upstream moved event sending into an `EventDispatcher`; kept the fork's no-op `trackEvent` alongside upstream's new `sendEvent`
- `YamlFluentCommand.kt`: upstream resolves flow paths through a `FileAccessScope` and passes a `ResolutionContext` instead of `flowPath`; shared-flow aliases (`app/<package>/...`) are resolved first and then passed through the scope like any other path. `extractComponentWithAI` now reads `context.flowPath`
- `LocalSimulatorUtils.terminate`: kept the fork's expected-error handling (`Unable to lookup in current state: Shutdown`) and added upstream's `InterruptedException` rethrow
- `IOSDriver.kt`, `IOSDriverTest.kt`, `IntegrationTest.kt`, `CHANGELOG.md`, README table of contents: both sides added at the same spot; kept both
- Driver binaries (`maestro-app.apk`, `maestro-server.apk`, iOS simulator zips): took upstream's. The fork has no Android driver source changes, and its iOS runner changes are build settings (iOS 15 deployment target, build-script root check), not runner code
- `RunOutputStaysInBundleTest` (new upstream): classified the fork's `assertLanguageWithAI`, `extractPointWithAI`, `extractComponentWithAI`, `setDeviceLocale` and `sleep` as creating no files. `assertVisual` is listed as a known exception: it still writes its baseline and diff images outside the run's bundle
- `maestro-android` `compileSdk`/`targetSdk` held at 36 instead of upstream's 37 (`378af0c3`): the Jenkins agents lack the API 37 platform and the `maestro-pr-check` build failed with `Failed to find target with hash string 'android-37'`. The driver code uses no API 37 APIs. Move to 37 once CI has the platform

#### 2026-09: sync to upstream v2.10.0 (`75e4a03d`)

Merged `upstream/main` (2.7.0 -> 2.10.0, 36 upstream commits since the July sync point). The July 2026 sync (`1da35688`) was a squash commit, so git's
recorded merge base was stale (v2.6.0) and a plain merge reported 41 conflicts. The merge was computed against the upstream commit
that squash actually matched (`1b8564d5`), which left 5 real conflicts. Manual reconciliation:

- `TestSuiteInteractor.kt`: kept the recording/GCS-upload block; the flow duration handed to reports is now upstream's `kotlin.time.Duration`. Upstream removed `TimeUtils.durationInSeconds`, so the fork's "execution ended in N seconds" line does the same whole-second rounding inline
- `YamlNavigationAction`: added `Sleep("sleep")` to upstream's new enum so `action: sleep` keeps working
- `Commands.kt`: added `yamlString()` to upstream's new `setDarkMode`/`toggleDarkMode`/`assertDarkMode`/`assertLightMode` commands (the fork's `Command` interface requires it)
- Restored the iOS simulator driver artifacts under `maestro-ios-driver/src/main/resources/driver-iPhoneSimulator/` that the July squash had dropped (same problem `aef75343` fixed after the May sync)
- Took upstream's `maestro-cli/mcp-viewer/package-lock.json` and `.nvmrc` verbatim; the July squash had regenerated the lockfile without the `libc` fields and kept an older Node version

#### 2026-07: sync to upstream v2.7.0 (#9)

Upstream was squashed into one commit (`1da35688`), merged as `e6d6e441`. The squash dropped the iOS simulator driver artifacts and regenerated
`maestro-cli/mcp-viewer/package-lock.json`, both repaired in the September sync above.

#### 2026-06, 2026-05, 2026-04: syncs from upstream (#8, #6, #3)

Merges of upstream `main` (`7fdefdd0`, `fbfc0960`, `d2d9c9b5`, the last made in `4fef94d4`); the latest upstream tags they
contain are v2.6.0, v2.4.0 and v2.3.0. The June sync removed the bundled Studio, and with it the
fork's `studio --flow` (see Removed).

#### 2026-03: sync from upstream (`5cb421fa`, `618357f7`)

Conflicts resolved in favour of the fork's changes: `XCTestIOSDevice` kept the retry for transient
`kAXErrorInvalidUIElement` errors; `Orchestra` kept `evaluateCommands`, the public
`executeCommands` and the AI extraction methods, and adopted upstream's `jsEngineFactory` and
`normalizeScreenshotPath`.

#### 2026-02: sync from upstream (`187eec8c`)

Followed by `5e321e20` (fix compilation after the merge: `yamlString()` for upstream's new
`AssertScreenshotCommand`, duplicate imports in `Orchestra`) and `274a9386` (Android driver APK).

#### Earlier syncs

**Commits:**
- `c4f6750e` Merge pull request #27 from dincozdemir/UP-4194/sync_fork_from_main
- `871ac0b2` merge upstream with fork
- `0dfd69ac` merge upstream with fork
- `7c42924b` Merge pull request #25 from dincozdemir/UP-4127/sync_for_from_upstream
- `da786191` Merge remote-tracking branch 'upstream/main' into UP-4127/sync_for_from_upstream
- `ba7c4613` Merge pull request #24
- `f8150294` Merge pull request #23 from dincozdemir/UP-4077/maestro_recordings
- `3bac885e` Merge pull request #22 from dincozdemir/UP-4077/maestro_recordings
- `65791264` Merge pull request #21 from dincozdemir/UP-4077/maestro_recordings
- `bee22507` Merge pull request #20 from dincozdemir/UP-4077/maestro_recordings
- `10bf0502` Merge pull request #19 from dincozdemir/UP-4077/maestro_recordings
- `d47b9024` Merge pull request #18 from dincozdemir/UP-4094/sync_maestor_repo
- `66afa132` sync fork from main
- `3cdad3d7` Merge pull request #17 from dincozdemir/update_fork
- `fbfec54a` sync for from base repo
- `8da6906c` Merge pull request #16 from dincozdemir/disable-excetion-file-handle-close
- `18646478` Merge pull request #15 from dincozdemir/UP-4047/add_maestro_video_recordings
- `6f5949a6` Merge branch 'main' into UP-4047/add_maestro_video_recordings
- `e8164046` Merge pull request #14 from dincozdemir/UP-4046/print_flow_start_execution
- `8e1eb4d7` Merge pull request #13 from dincozdemir/UP-4043/ci_nightly_jobs_fail
- `5bf3c282` Merge pull request #12 from dincozdemir/UP-4043/ci_nightly_jobs_fail
- `3deb48c1` Merge pull request #11 from dincozdemir/fix-view-heirarchy-issues
- `f1edd5de` Merge pull request #10 from dincozdemir/UP-4011/view_heirarhy_failure
- `b800d21c` Merge pull request #8 from dincozdemir/UP-3870/ignore_shutdown_error
- `2d214620` Merge pull request #9 from dincozdemir/revert-7-revert-6-UP-3870/ignore_shutdown_error
- `3fa60d71` Merge pull request #7 from dincozdemir/revert-6-UP-3870/ignore_shutdown_error
- `8ca8b5cb` Merge pull request #6 from dincozdemir/UP-3870/ignore_shutdown_error
- `26bb8730` sync for from repo
- `5316eb28` Merge pull request #5 from dincozdemir/distributing-shards-on-different-ports-from-give-port
- `1d76d83f` Merge pull request #4 from dincozdemir/fix-maestro-api-key-removal-local
- `357f81de` Merge remote-tracking branch 'origin/main'
- `6b7de5e1` sync fork with main repo
- `b814f465` Merge pull request #2 from dincozdemir/restructure-tests-directories
- `e58ea084` Merge pull request #1 from dincozdemir/driver-port
- `c0553208` Merge branch 'mobile-dev-inc:main' into main
- `7403d39f` Merge branch 'mobile-dev-inc:main' into main
- `3a34522b` fix: merge upstream
- `84aca266` feat: merge upstream
- `315a6787` Merge branch 'mobile-dev-inc:main' into main
- `af99e25f` Merge branch 'mobile-dev-inc:main' into main
- `3be6cc11` Merge branch 'mobile-dev-inc:main' into main
- `bbfd2405` Merge remote-tracking branch 'origin/main'
- `0f9492e3` Merge branch 'mobile-dev-inc:main' into main
- `5ccd9d98` Merge branch 'mobile-dev-inc:main' into main
- `23ddfa93` Merge branch 'mobile-dev-inc:main' into main
- `0737dfd1` Merge branch 'mobile-dev-inc:main' into main
- `c03f113e` Merge branch 'mobile-dev-inc:main' into main
- `625fd447` feat: merger
- `36693ac5` Merge branch 'mobile-dev-inc:main' into main
- `a9d873ea` Merge pull request #26 from dincozdemir/UP-4157/disable_local_recording

---

```
  Built with ❤️ by Maestro.dev
```
