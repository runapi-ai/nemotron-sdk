# frozen_string_literal: true

Dir.chdir(__dir__) do

  Gem::Specification.new do |spec|
    spec.name = "runapi-nemotron"
    spec.version = "0.1.1"
    spec.metadata["runapi_slug"] = "nemotron"
    spec.authors = ["RunAPI"]
    spec.email = ["contact@runapi.ai"]

    spec.summary = "Nemotron SDK for RunAPI"
    spec.description = "Transcribe audio with Nemotron 3.5 through the asynchronous speech-to-text API.\nCreate a task with `model: \"nemotron-3.5-transcribe\"` and `source_audio_url`, then fetch its result by task ID.\nOptional `timestamps` includes word timestamps and `target_language` selects the transcription language. Omit `target_language` when `timestamps` is true.\nCompleted results contain `text`, fractional-second `duration`, a transcript `url`, and `expires_at`."
    spec.homepage = "https://runapi.ai/models/nemotron"
    spec.license = "Apache-2.0"
    spec.required_ruby_version = ">= 3.1.0"
    spec.metadata["homepage_uri"] = "https://runapi.ai/models/nemotron"
    spec.metadata["documentation_uri"] = "https://github.com/runapi-ai/nemotron-sdk/blob/main/ruby/README.md"
    spec.metadata["source_code_uri"] = "https://github.com/runapi-ai/nemotron-sdk"
    spec.metadata["bug_tracker_uri"] = "https://github.com/runapi-ai/nemotron-sdk/issues"
    spec.metadata["changelog_uri"] = "https://github.com/runapi-ai/nemotron-sdk/blob/main/CHANGELOG.md"


    spec.files = Dir.glob("lib/**/*") + %w[LICENSE README.md]
    spec.extra_rdoc_files = ["README.md"]
        spec.require_paths = ["lib"]

    spec.add_dependency "runapi-core", "~> 0.6.1"
  end
end
