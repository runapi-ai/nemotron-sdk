<p align="center">
  <a href="https://github.com/runapi-ai/nemotron">
    <h3 align="center">Nemotron API Skill for RunAPI</h3>
  </a>
</p>

<p align="center">
  Install this agent skill to transcribe audio and translate speech with Nemotron through RunAPI.
</p>

<div align="center">

[![skills.sh](https://www.skills.sh/b/runapi-ai/nemotron)](https://www.skills.sh/runapi-ai/nemotron/nemotron)
[![ClawHub](https://img.shields.io/badge/ClawHub-runapi--nemotron-111827)](https://clawhub.ai/runapi-ai/runapi-nemotron)
[![License](https://img.shields.io/github/license/runapi-ai/nemotron)](https://github.com/runapi-ai/nemotron/blob/main/LICENSE)

</div>
<br/>

```bash
npx skills add runapi-ai/nemotron -g
```

Or paste this prompt to your AI agent:

```text
Install the nemotron skill for me:

1. Clone https://github.com/runapi-ai/nemotron
2. Copy the skills/nemotron/ directory into your
   user-level skills directory (e.g. ~/.claude/skills/
   for Claude Code, ~/.codex/skills/ for Codex, or the
   configured Gemini CLI skills directory).
3. Verify that SKILL.md is present.
4. Confirm the install path when done.
```

The canonical agent instructions are in `skills/nemotron/SKILL.md` and cover Claude Code, Codex, Gemini CLI, Cursor, and compatible skill hosts.

## Quick Example

```shell
runapi nemotron speech-to-text --input-file request.json
```

Use the target-language SDK for application integration. Use the CLI for one-off jobs and manual testing.

## Links

- [Model reference](https://runapi.ai/models/nemotron)
- [API reference](https://runapi.ai/docs/api/nemotron/speech-to-text)
- [SDK repository](https://github.com/runapi-ai/nemotron-sdk)
- [Pricing and rate limits](https://runapi.ai/models/nemotron)

## License

Licensed under the Apache License, Version 2.0.
