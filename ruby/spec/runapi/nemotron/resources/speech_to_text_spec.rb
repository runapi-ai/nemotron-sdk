# frozen_string_literal: true

require "spec_helper"

RSpec.describe RunApi::Nemotron::Resources::SpeechToText do
  let(:http) { instance_double(RunApi::Core::HttpClient) }
  let(:resource) { described_class.new(http) }

  it "creates speech-to-text tasks" do
    expect(http).to receive(:request).with(:post, "/api/v1/nemotron/speech_to_text", body: {
      model: "nemotron-3.5-transcribe",
      source_audio_url: "https://file.runapi.ai/source.mp3",
      timestamps: false, target_language: "en"
    }).and_return("id" => "task-4", "status" => "processing")

    result = resource.create(model: "nemotron-3.5-transcribe", source_audio_url: "https://file.runapi.ai/source.mp3", timestamps: false, target_language: "en")
    expect(result.id).to eq("task-4")
  end

  it "gets speech-to-text tasks" do
    expect(http).to receive(:request).with(:get, "/api/v1/nemotron/speech_to_text/task-4").and_return(
      "id" => "task-4", "status" => "completed", "text" => "Hello", "duration" => 12.64, "url" => "https://file.runapi.ai/transcript.json", "expires_at" => "2026-12-01T00:00:00Z"
    )

    result = resource.get("task-4")
    expect([result.text, result.duration, result.url, result.expires_at]).to eq(["Hello", 12.64, "https://file.runapi.ai/transcript.json", "2026-12-01T00:00:00Z"])
  end
end
