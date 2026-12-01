# frozen_string_literal: true

module RunApi
  module Nemotron
    module Types
      class SpeechToTextResponse < RunApi::Core::TaskResponse
        optional :text, String
        optional :duration, Float
        optional :url, String
        optional :expires_at, String
      end

      class CompletedSpeechToTextResponse < SpeechToTextResponse
        required :text, String
        required :duration, Float
        required :url, String
        required :expires_at, String
      end
    end
  end
end
