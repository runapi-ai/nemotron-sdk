package ai.runapi.nemotron;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ai.runapi.core.http.HttpRequest;
import ai.runapi.core.http.HttpResponse;
import ai.runapi.core.http.HttpTransport;
import ai.runapi.core.json.Json;
import ai.runapi.nemotron.types.SpeechToTextParams;
import ai.runapi.nemotron.types.SpeechToTextResponse;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import org.junit.jupiter.api.Test;

class NemotronClientTest {
  @Test
  void createsAndGetsTranscription() throws Exception {
    Stub transport = new Stub();
    NemotronClient client = NemotronClient.builder().apiKey("test").transport(transport).build();
    SpeechToTextParams params = SpeechToTextParams.builder()
        .model("nemotron-3.5-transcribe")
        .sourceAudioUrl("https://cdn.runapi.ai/public/samples/voice.mp3")
        .timestamps(false)
        .targetLanguage("en")
        .build();

    assertEquals("task_1", client.speechToText().create(params).getId());
    assertEquals("POST", transport.request.getMethod().name());
    assertEquals("/api/v1/nemotron/speech_to_text", transport.request.getPath());
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    transport.request.getBody().writeTo(bytes);
    assertEquals(Json.mapper().readTree("{\"model\":\"nemotron-3.5-transcribe\",\"source_audio_url\":\"https://cdn.runapi.ai/public/samples/voice.mp3\",\"timestamps\":false,\"target_language\":\"en\"}"), Json.mapper().readTree(bytes.toByteArray()));

    SpeechToTextResponse result = client.speechToText().get("task_1");
    assertEquals("GET", transport.request.getMethod().name());
    assertEquals("/api/v1/nemotron/speech_to_text/task_1", transport.request.getPath());
    assertEquals("Hello", result.getText());
    assertEquals(12.64, result.getDuration());
    assertEquals("https://file.runapi.ai/transcript.json", result.getUrl());
    assertEquals("2026-12-01T00:00:00Z", result.getExpiresAt());
  }

  private static final class Stub implements HttpTransport {
    private HttpRequest request;

    public HttpResponse send(HttpRequest request) {
      this.request = request;
      String response = "{\"id\":\"task_1\",\"status\":\"completed\",\"text\":\"Hello\","
          + "\"duration\":12.64,\"url\":\"https://file.runapi.ai/transcript.json\","
          + "\"expires_at\":\"2026-12-01T00:00:00Z\"}";
      return new HttpResponse(200, response, Collections.emptyMap());
    }

    public void close() {}
  }
}
