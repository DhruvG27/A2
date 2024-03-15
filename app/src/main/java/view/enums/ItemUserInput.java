package view.enums;

/**
 * enum for menu options.
 */
public enum ItemUserInput {
  LIST_ITEMS(1),
  CREATE_ITEM(2),
  CHANGE_ITEM_INFO(3),
  DELETE_ITEM(4),
  PREV_MENU(0);

  private int value;

  ItemUserInput(int value) {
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
  public static ItemUserInput fromValue(int inputChar) {
    for (ItemUserInput input : values()) {
      if (input.getValue() == inputChar) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
