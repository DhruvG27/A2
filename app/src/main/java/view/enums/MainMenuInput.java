package view.enums;

/**
 * enum for menu options.
 */
public enum MainMenuInput {
  MEMBER_MENU(1),
  ITEM_MENU(2),
  CONTRACT_MENU(3),
  ADVANCE_DAY(4),
  QUIT(0);

  private int value;

  MainMenuInput(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }

  /**
   * Checking Inout.
   *
   * @param inputChar input value
   * @return char
   */
  public static MainMenuInput fromValue(int inputChar) {
    for (MainMenuInput input : values()) {
      if (input.getValue() == inputChar) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
