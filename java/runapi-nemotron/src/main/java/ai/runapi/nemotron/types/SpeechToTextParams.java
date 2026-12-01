package ai.runapi.nemotron.types;

import ai.runapi.core.types.ParamSupport;
import java.util.Map;
import java.util.LinkedHashMap;

/** Parameters for Nemotron audio transcription. */
public final class SpeechToTextParams {
  private final String sourceAudioUrl;
  private final String model;
  private final Boolean timestamps;
  private final String targetLanguage;
  private final String callbackUrl;

  private SpeechToTextParams(Builder builder) {
    this.sourceAudioUrl = builder.sourceAudioUrl;
    this.model = builder.model;
    this.timestamps = builder.timestamps;
    this.targetLanguage = builder.targetLanguage;
    this.callbackUrl = builder.callbackUrl;
  }

  /** Creates a transcription request builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Returns the public endpoint key. */
  public String action() {
    return "nemotron/speech-to-text";
  }

  /** Converts the request to its JSON body. */
  public Map<String, Object> toMap() {
    Map<String, Object> raw = new LinkedHashMap<String, Object>();
    raw.put("source_audio_url", sourceAudioUrl);
    raw.put("model", model);
    raw.put("timestamps", timestamps);
    raw.put("target_language", targetLanguage);
    raw.put("callback_url", callbackUrl);
    return ParamSupport.compact(raw);
  }

  /** Builder for transcription parameters. */
  public static final class Builder {
    private String sourceAudioUrl;
    private String model;
    private Boolean timestamps;
    private String targetLanguage;
    private String callbackUrl;

    private Builder() {}

    /** Sets the public URL of the audio to transcribe. */
    public Builder sourceAudioUrl(String value) {
      this.sourceAudioUrl = value;
      return this;
    }

    /** Sets the transcription model slug. */
    public Builder model(String value) {
      this.model = value;
      return this;
    }

    /** Sets the whether to include word timestamps. */
    public Builder timestamps(Boolean value) {
      this.timestamps = value;
      return this;
    }

    /** Sets the target language code, omitted when timestamps is true. */
    public Builder targetLanguage(String value) {
      this.targetLanguage = value;
      return this;
    }

    /** Sets the HTTPS callback URL. */
    public Builder callbackUrl(String value) {
      this.callbackUrl = value;
      return this;
    }

    /** Sets the transcription model from a typed value. */
    public Builder model(SpeechToTextModel value) {
      this.model = value.value();
      return this;
    }

    /** Builds immutable transcription parameters. */
    public SpeechToTextParams build() {
      return new SpeechToTextParams(this);
    }
  }
}
