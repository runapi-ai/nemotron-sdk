package ai.runapi.nemotron;

import ai.runapi.core.BaseClient;
import ai.runapi.core.ClientOptions;
import ai.runapi.core.http.HttpTransport;
import java.net.URI;
import ai.runapi.nemotron.resources.SpeechToTextResource;

/** Nemotron model-family Java SDK client. */
public final class NemotronClient extends BaseClient {
  private final SpeechToTextResource speechToText;

  private NemotronClient(ClientOptions options) {
    super(options);
    this.speechToText = new SpeechToTextResource(transport(), options());
  }

  /** Creates a new NemotronClient builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Speech To Text operations. */
  public SpeechToTextResource speechToText() {
    return speechToText;
  }

  /** Builder for {@link NemotronClient}. */
  public static final class Builder extends BaseClient.Builder<Builder> {
    private Builder() {}

    /** Sets the API key. If omitted, the SDK reads {@code RUNAPI_API_KEY}. */
    @Override
    public Builder apiKey(String value) {
      return super.apiKey(value);
    }

    /** Sets the RunAPI base URL. If omitted, the SDK reads {@code RUNAPI_BASE_URL}. */
    @Override
    public Builder baseUrl(String value) {
      return super.baseUrl(value);
    }

    /** Sets the RunAPI base URL from a URI. */
    @Override
    public Builder baseUrl(URI value) {
      return super.baseUrl(value);
    }

    /** Sets a custom HTTP transport. User-provided transports are not closed by SDK clients. */
    @Override
    public Builder transport(HttpTransport value) {
      return super.transport(value);
    }

    /** Builds an immutable NemotronClient. */
    @Override
    public NemotronClient build() {
      return new NemotronClient(options.build());
    }
  }
}
