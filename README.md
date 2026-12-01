<p align="center"><a href="https://runapi.ai"><img src="https://runapi.ai/icon.svg" height="56" alt="RunAPI"></a></p>

<p align="center"><a href="https://github.com/runapi-ai/nemotron-sdk">Nemotron API SDK for RunAPI</a></p>

Nemotron audio transcription SDKs for JavaScript, Python, Ruby, Go, Java, and PHP on RunAPI.

[![npm](https://img.shields.io/npm/v/@runapi.ai/nemotron)](https://www.npmjs.com/package/@runapi.ai/nemotron)
[![PyPI](https://img.shields.io/pypi/v/runapi-nemotron)](https://pypi.org/project/runapi-nemotron/)
[![RubyGems](https://img.shields.io/gem/v/runapi-nemotron)](https://rubygems.org/gems/runapi-nemotron)
[![Go Reference](https://pkg.go.dev/badge/github.com/runapi-ai/nemotron-sdk/go.svg)](https://pkg.go.dev/github.com/runapi-ai/nemotron-sdk/go)
[![License](https://img.shields.io/github/license/runapi-ai/nemotron-sdk)](https://github.com/runapi-ai/nemotron-sdk/blob/main/LICENSE)

Transcribe audio or translate speech asynchronously with NVIDIA Nemotron 3.5 (`nemotron-3.5-transcribe`).
Use `create()` and `get()` for asynchronous workflows, or `run()` to poll until completion.
Optional `timestamps` adds word timing and speaker labels to the downloadable result JSON; omit `target_language` when `timestamps` is `true`.

## Install

```bash
npm install @runapi.ai/nemotron
```

See the [SDK guides](https://runapi.ai/docs/resources/sdks) for Python, Ruby, Go, and Java installation.
The [PHP package](https://github.com/runapi-ai/nemotron-php) has its own Composer installation guide.

## References

- [API reference](https://runapi.ai/docs/api/nemotron/speech-to-text)
- [Models and pricing](https://runapi.ai/models/nemotron)

## License

Licensed under the Apache License, Version 2.0.
