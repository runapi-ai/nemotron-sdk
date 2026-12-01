package nemotron

import "github.com/runapi-ai/core-sdk/go/core"

type SpeechToTextParams struct {
	SourceAudioURL string `json:"source_audio_url" help:"required; public URL of the audio to transcribe"`
	Model          string `json:"model" help:"required; transcription model"`
	Timestamps     *bool  `json:"timestamps,omitempty" help:"optional; include word timestamps; defaults to false"`
	TargetLanguage string `json:"target_language,omitempty" help:"optional; target language code"`
	CallbackURL    string `json:"callback_url,omitempty" help:"optional; HTTPS callback URL"`
}

type SpeechToTextResponse struct {
	ID        string          `json:"id"`
	Status    string          `json:"status"`
	Error     string          `json:"error,omitempty"`
	Usage     *core.TaskUsage `json:"usage,omitempty"`
	Text      string          `json:"text,omitempty"`
	Duration  float64         `json:"duration,omitempty"`
	URL       string          `json:"url,omitempty"`
	ExpiresAt string          `json:"expires_at,omitempty"`
}

func (r SpeechToTextResponse) GetID() string     { return r.ID }
func (r SpeechToTextResponse) GetStatus() string { return r.Status }
func (r SpeechToTextResponse) GetError() string  { return r.Error }
