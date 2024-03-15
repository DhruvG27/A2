package view.enums;

/**
 * enum for menu options.
 */
public enum AdvanceDayInput {
  PREV_MENU(0),
  ADVANCE_DAY(1);

  private int value;

  AdvanceDayInput(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }

  /**
   * Checking Inout.
   *
   * @param value input value
   * @return char
   */
  public static AdvanceDayInput fromValue(int value) {
    for (AdvanceDayInput input : values()) {
      if (input.getValue() == value) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + value);
  }
}
