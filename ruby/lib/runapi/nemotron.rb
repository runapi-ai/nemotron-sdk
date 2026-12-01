# frozen_string_literal: true

require "runapi/core"
require_relative "nemotron/types"
require_relative "nemotron/resources/speech_to_text"
require_relative "nemotron/client"

module RunApi
  module Nemotron
    AuthenticationError = RunApi::Core::AuthenticationError
    RateLimitError = RunApi::Core::RateLimitError
    InsufficientCreditsError = RunApi::Core::InsufficientCreditsError
    NotFoundError = RunApi::Core::NotFoundError
    ValidationError = RunApi::Core::ValidationError
    TaskFailedError = RunApi::Core::TaskFailedError
    TaskTimeoutError = RunApi::Core::TaskTimeoutError
  end
end
