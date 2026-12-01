from runapi.core import TaskResponse, optional, required

class SpeechToTextResponse(TaskResponse):
    text = optional(str)
    duration = optional(float)
    url = optional(str)
    expires_at = optional(str)

class CompletedSpeechToTextResponse(SpeechToTextResponse):
    text = required(str)
    duration = required(float)
    url = required(str)
    expires_at = required(str)
