# Nemotron Java SDK for RunAPI

[![Maven Central](https://img.shields.io/maven-central/v/ai.runapi/runapi-nemotron)](https://central.sonatype.com/artifact/ai.runapi/runapi-nemotron)

Transcribe audio with Nemotron 3.5 through the asynchronous speech-to-text API.
Create a task with `model: "nemotron-3.5-transcribe"` and `source_audio_url`, then fetch its result by task ID.
Optional `timestamps` includes word timestamps and `target_language` selects the transcription language. Omit `target_language` when `timestamps` is true.
Completed results contain `text`, fractional-second `duration`, a transcript `url`, and `expires_at`.

## Requirements

The SDK targets Java 8 bytecode and is tested on Java 8, 11, 17, and 21.

## Install

```kotlin
dependencies {
  implementation("ai.runapi:runapi-nemotron:0.1.1")
}
```

```xml
<dependency>
  <groupId>ai.runapi</groupId>
  <artifactId>runapi-nemotron</artifactId>
  <version>0.1.1</version>
</dependency>
```

## Quick start

```java
import ai.runapi.nemotron.NemotronClient;
import ai.runapi.nemotron.types.CompletedSpeechToTextResponse;
import ai.runapi.nemotron.types.SpeechToTextModel;
import ai.runapi.nemotron.types.SpeechToTextParams;

NemotronClient client = NemotronClient.builder()
    .apiKey(System.getenv("RUNAPI_API_KEY"))
    .build();

CompletedSpeechToTextResponse result = client.speechToText().run(
    SpeechToTextParams.builder()
        .model(SpeechToTextModel.NEMOTRON_3_5_TRANSCRIBE)
        .sourceAudioUrl("https://cdn.runapi.ai/public/samples/voice.mp3")
        .build()
);
```

## Links

- [Model documentation](https://runapi.ai/models/nemotron)
- [Pricing](https://runapi.ai/models/nemotron)
- [SDK guide](https://runapi.ai/docs/resources/sdks)
- [Repository](https://github.com/runapi-ai/nemotron-sdk)

## License

Licensed under the Apache License, Version 2.0.
