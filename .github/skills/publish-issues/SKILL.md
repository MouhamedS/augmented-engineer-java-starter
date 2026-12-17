---
name: publish-issues
description: Publish existing issue Markdown files from docs/features to GitHub via the GitHub MCP server, checking for duplicates before creating issues. Use when local issue files already exist and need to be synchronized to GitHub.
---
# Instructions
1. Determine the scope from the user's request: a file, a feature folder, or a pattern. Default to `docs/features/**/*.md`. Before creating any issue, confirm the target repository and the list of files with the user.
2. Resolve the target repository from the `origin` GitHub remote (`git remote get-url origin`) and extract `owner` and `repo`. Ask the user if the remote is missing, is not a GitHub URL, or if another repository is intended.
3. For each issue file:
    1. Read the file.
    2. Use the first level-one heading (`# ...`) as the issue `title`, without the `#` prefix.
    3. Use the remaining Markdown content (everything after the title line, trimmed) as the issue `body`.
    4. Report and skip the file if it has no level-one heading or an empty body.
4. Check for an existing issue before creating a new one:
    1. Search GitHub issues by exact title, including closed issues, using the GitHub MCP search tool (`search_issues`, or `list_issues` when appropriate).
    2. If an issue with the same title already exists, do not create a duplicate. Report its number and URL, and update its body only if the user requested synchronization.
5. Create each missing issue using the GitHub MCP issue creation tool (`issue_write` with `method: create`, or `create_issue` depending on the MCP server version) with the extracted `title` and `body` and the resolved `owner` and `repo`.
6. Report a summary table containing the file path, title, action (`created`, `skipped`, `updated`, or `failed`), and issue number or URL. Do not stop the batch when one issue fails; report each failure individually.

# Notes
- The local Markdown files remain the source of truth.
- If the GitHub MCP server or its issue tools are unavailable, stop and report the limitation without modifying the local files.
- Do not create issues for features that are already implemented unless the user explicitly asks; check `FEATURES.md` or ask which feature folders to publish.
- Titles must remain unique per module file; keep the module name from each file title.
