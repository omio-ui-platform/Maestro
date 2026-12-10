---
name: fork-changelog
description: Use before opening or updating a pull request in this fork, and whenever a change is finished and about to be committed for a PR — "open a PR", "create the PR", "push it and open the PR", "add a changelog entry", "update the fork changelog", "does this need a changelog". Decides whether the change needs a README Fork Changelog entry and writes it in the house format with the PR number.
---

# Fork Changelog entry

Every PR that changes what the fork does or ships compared with upstream adds or updates an entry in the `README.md` `## Fork Changelog` section, in the same PR. The agentic review (`review-configs/core-rubric.json`) raises a **critical** finding when an entry is missing, has no PR number, or misstates the change. There is no opt-out marker: you decide whether one is needed.

## 1. Decide whether an entry is needed

Read the whole branch diff against `main`:

```bash
git fetch -q origin main
git diff origin/main...HEAD --stat
git diff origin/main...HEAD
```

**Needs an entry** — anything that changes what the fork does or ships: commands, CLI flags, env vars, defaults, console output, report formats, features, fixes, removals, build, dependency and CI changes, and the review or ownership setup (`review-configs/`, `.github/CODEOWNERS`).

**No entry** — typo, comment and formatting fixes; test-only changes; corrections to existing changelog entries; docs that don't describe a behavior change.

If no entry is needed, say so in one line with the reason and stop. Don't add a marker to the PR.

If an entry is already on the branch (`git diff origin/main...HEAD -- README.md`), check it still matches the diff and has the PR number, then stop.

## 2. Pick the place

Read the current section: `awk '/^## Fork Changelog/{f=1} f' README.md`.

| Change | Heading |
|---|---|
| New command, flag, env var, feature | `### Added` |
| Different behavior, defaults, build, deps, CI | `### Changed` |
| Bug fix, stability | `### Fixed` |
| Deleted feature or code | `### Removed` |
| Upstream sync | `### Sync with Upstream`, newest first, `#### YYYY-MM: sync to upstream vX.Y.Z (#N)` |

If an existing `####` entry covers the same feature, extend it (add a sentence or bullet, append the PR number to its `**PRs:**` line) instead of adding a new one. Otherwise add a new `####` entry at the top of its category.

## 3. Write it

```markdown
#### <Feature name, with the command or flag in backticks>

What the change does for someone using the fork: the behavior, the flag or env var and its
default, the console output the pipeline reads. Not the PR title, not the implementation steps.
Include a short YAML or shell example when it introduces syntax.

**PRs:** #N
```

- Wrap lines near 100 characters, like the surrounding entries.
- State only what the diff shows. If you can't tell from the code how something behaves, read the code; don't guess.
- PRs are squash-merged, so cite the PR number, never a branch commit hash.

## 4. Get the PR number

- **PR already open:** `gh pr list --repo omio-ui-platform/Maestro --head "$(git branch --show-current)" --json number -q '.[0].number'`.
- **No PR yet:** write the entry with everything except the number, show it to the user, open the PR, then fill in `**PRs:** #N` from the URL `gh pr create` prints and commit it to the same branch. The review reads the PR head, so the number must be pushed before the `in-review` label goes on or the next review runs.

Always pass `--repo omio-ui-platform/Maestro` to `gh` in this checkout: the default remote resolves to upstream.

## 5. Commit

Follow the user's commit rules: show the one-line message first (e.g. `docs: add <feature> to the Fork Changelog`), commit or push only when they ask, no co-author line.
