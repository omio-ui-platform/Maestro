# Reconciled Agentic Review

Pull requests in this fork can get an automated review from the Reconciled Agentic Review GitHub
App, which posts as `reconciled-agentic-review[bot]`. The files in this folder configure it; the
review engine itself lives outside this repository.

## Getting a review

Add the `in-review` label. While the PR carries it, a new review also starts on every push, when
the PR is reopened or marked ready for review, and when its base branch changes.

- Only PRs from a branch of this repository are reviewed, never PRs from forks.
- To answer the review, reply in a thread it opened, or mention `[agentic-review]` in a comment.
  Only replies from the repository's owners, members and collaborators count.

## Files

| File | What it sets |
| --- | --- |
| `inputs.json` | `repository`: this repository's name. `protectedBases`: the base branches whose reviews are sent to the code owners. |
| `teams.json` | `ownershipMap`: the file that lists the code owners. `slack`: each team's Slack channel and the group mentioned in review requests. `routing`: where each team's internal review requests go. |
| [`../.github/CODEOWNERS`](../.github/CODEOWNERS) | Which team owns which files. |
