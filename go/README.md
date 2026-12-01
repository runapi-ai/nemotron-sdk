# Nemotron SDK for RunAPI

Transcribe audio with Nemotron 3.5 through the asynchronous speech-to-text API.
Create a task with `model: "nemotron-3.5-transcribe"` and `source_audio_url`, then fetch its result by task ID.
Optional `timestamps` includes word timestamps and `target_language` selects the transcription language. Omit `target_language` when `timestamps` is true.
Completed results contain `text`, fractional-second `duration`, a transcript `url`, and `expires_at`.

[Model documentation](https://runapi.ai/models/nemotron) · [Pricing](https://runapi.ai/models/nemotron) · [SDK guide](https://runapi.ai/docs/resources/sdks)

```sh
go get github.com/runapi-ai/nemotron-sdk/go
```
