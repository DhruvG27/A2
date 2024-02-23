package view.enums;

/**
 * enum for menu options.
 */
public enum AdvanceDayInput {
  PREV_MENU("0"),
  ADVANCE_DAY("1");

  private String value;

  AdvanceDayInput(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  /**
   * Checking Inout.
   *
   * @param inputChar input value
   * @return char
   */
  public static AdvanceDayInput fromString(String inputChar) {
    for (AdvanceDayInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
