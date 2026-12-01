package ai.runapi.nemotron.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for speech to text operations. */
public final class SpeechToTextModel extends NemotronValue {
  /** speech-to-text model slug. */
  public static final SpeechToTextModel NEMOTRON_3_5_TRANSCRIBE = new SpeechToTextModel("nemotron-3.5-transcribe");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public SpeechToTextModel(String value) {
    super(value);
  }
}
