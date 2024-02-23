package view.enums;

/**
 * enum for menu options.
 */
public enum ItemUserInput {
  LIST_ITEMS("1"),
  CREATE_ITEM("2"),
  CHANGE_ITEM_INFO("3"),
  DELETE_ITEM("4"),
  PREV_MENU("0");

  private String value;

  ItemUserInput(String value) {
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
  public static ItemUserInput fromString(String inputChar) {
    for (ItemUserInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
