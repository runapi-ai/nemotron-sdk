"""Nemotron audio transcription client."""

from typing import Any, Optional

from runapi.core import ProviderClient

from .resources.speech_to_text import SpeechToText


class NemotronClient(ProviderClient):
    def __init__(self, api_key: Optional[str] = None, **options: Any) -> None:
        super().__init__(api_key, **options)
        self.speech_to_text = SpeechToText(self._http)
