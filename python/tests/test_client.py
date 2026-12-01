from runapi.nemotron import NemotronClient

class FakeHttp:
    def __init__(self):
        self.calls = []
    def request(self, method, path, body=None, options=None):
        self.calls.append((method, path, body))
        return {"id": "task_1", "status": "completed", "text": "Hello", "duration": 12.64, "url": "https://file.runapi.ai/transcript.json", "expires_at": "2026-12-01T00:00:00Z"}

def test_transcription_create_and_get():
    http = FakeHttp()
    client = NemotronClient(api_key="test", http_client=http)
    task = client.speech_to_text.create(model="nemotron-3.5-transcribe", source_audio_url="https://cdn.runapi.ai/public/samples/voice.mp3", timestamps=False, target_language="en")
    assert task.id == "task_1"
    assert http.calls[0] == ("post", "/api/v1/nemotron/speech_to_text", {"model": "nemotron-3.5-transcribe", "source_audio_url": "https://cdn.runapi.ai/public/samples/voice.mp3", "timestamps": False, "target_language": "en"})
    result = client.speech_to_text.get(task.id)
    assert http.calls[1] == ("get", "/api/v1/nemotron/speech_to_text/task_1", None)
    assert (result.text, result.duration, result.url, result.expires_at) == ("Hello", 12.64, "https://file.runapi.ai/transcript.json", "2026-12-01T00:00:00Z")
