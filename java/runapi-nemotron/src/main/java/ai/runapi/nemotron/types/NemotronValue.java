package ai.runapi.nemotron.types;

import ai.runapi.core.types.RunApiValue;

abstract class NemotronValue extends RunApiValue {
  NemotronValue(String value) {
    super(value);
  }
}
