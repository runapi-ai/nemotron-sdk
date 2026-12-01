package nemotron

import (
	"context"
	"encoding/json"
	"github.com/runapi-ai/core-sdk/go/option"
	"net/http"
	"net/http/httptest"
	"testing"
)

func TestSpeechToTextCreateAndGet(t *testing.T) {
	requests := 0
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		requests++
		w.Header().Set("Content-Type", "application/json")
		if requests == 1 {
			if r.Method != "POST" || r.URL.Path != "/api/v1/nemotron/speech_to_text" {
				t.Errorf("unexpected create: %s %s", r.Method, r.URL.Path)
			}
			var body map[string]any
			json.NewDecoder(r.Body).Decode(&body)
			if body["model"] != "nemotron-3.5-transcribe" || body["source_audio_url"] != "https://cdn.runapi.ai/public/samples/voice.mp3" || body["timestamps"] != false || body["target_language"] != "en" {
				t.Errorf("body: %#v", body)
			}
			w.Write([]byte(`{"id":"task_1","status":"processing"}`))
		} else {
			if r.Method != "GET" || r.URL.Path != "/api/v1/nemotron/speech_to_text/task_1" {
				t.Errorf("unexpected get: %s %s", r.Method, r.URL.Path)
			}
			w.Write([]byte(`{"id":"task_1","status":"completed","text":"Hello","duration":12.64,"url":"https://file.runapi.ai/transcript.json","expires_at":"2026-12-01T00:00:00Z"}`))
		}
	}))
	defer server.Close()
	client, err := NewClient(option.WithAPIKey("test"), option.WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	timestamps := false
	task, err := client.SpeechToText.Create(context.Background(), SpeechToTextParams{Model: "nemotron-3.5-transcribe", SourceAudioURL: "https://cdn.runapi.ai/public/samples/voice.mp3", Timestamps: &timestamps, TargetLanguage: "en"})
	if err != nil || task.ID != "task_1" {
		t.Fatalf("create: %v %v", task, err)
	}
	result, err := client.SpeechToText.Get(context.Background(), task.ID)
	if err != nil {
		t.Fatal(err)
	}
	if result.Text != "Hello" || result.Duration != 12.64 || result.URL != "https://file.runapi.ai/transcript.json" || result.ExpiresAt != "2026-12-01T00:00:00Z" {
		t.Fatalf("result: %#v", result)
	}
}
