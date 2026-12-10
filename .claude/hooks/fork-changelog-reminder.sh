#!/bin/bash
# PreToolUse(Bash): when Claude is about to open or label a PR and the branch hasn't touched the
# README, tell it to run the fork-changelog skill. Never blocks: whether an entry is needed is
# Claude's call (see the skill), so this only makes sure the question gets asked.

command=$(jq -r '.tool_input.command // empty')
case "$command" in
  *"gh pr create"*|*"gh pr edit"*"in-review"*) ;;
  *) exit 0 ;;
esac

cd "${CLAUDE_PROJECT_DIR:-.}" || exit 0
base=$(git merge-base HEAD origin/main 2>/dev/null) || exit 0
git diff --quiet "$base" HEAD -- README.md || exit 0

jq -n '{hookSpecificOutput: {hookEventName: "PreToolUse", additionalContext:
  "This branch does not change README.md. Before this PR is opened or reviewed, use the fork-changelog skill to decide whether it needs a Fork Changelog entry; the agentic review treats a missing one as critical."}}'
