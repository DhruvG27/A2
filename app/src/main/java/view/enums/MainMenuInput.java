package view.enums;

/**
 * enum for menu options.
 */
public enum MainMenuInput {
  MEMBER_MENU("1"),
  PRINT("0"),
  ITEM_MENU("2"),
  CONTRACT_MENU("3"),
  ADVANCE_DAY("4"),
  QUIT("5");

  private String value;

  MainMenuInput(String value) {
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
  public static MainMenuInput fromString(String inputChar) {
    for (MainMenuInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
