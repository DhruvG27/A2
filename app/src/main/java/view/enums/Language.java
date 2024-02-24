package view.enums;

/**
 * enum for menu options.
 */
public enum Language {
  ENGLISH("en"),
  SWEDISH("sv");

  private String value;

  Language(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  /**
   * Checking Inout.
   *
   * @param value input value
   * @return char
   */
  public static Language fromValue(String value) {
    for (Language input : values()) {
      if (input.getValue().equals(value)) {
        return input;
      }
    }
    return Language.ENGLISH;
  }
}
