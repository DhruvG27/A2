package view.enums;

/**
 * enum for menu options.
 */
public enum ContractMenuUserInput {
  CREATE_CONTRACT(1),
  PREV_MENU(0);

  private int value;

  ContractMenuUserInput(int value) {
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
  public static ContractMenuUserInput fromValue(int value) {
    for (ContractMenuUserInput input : values()) {
      if (input.getValue() == value) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + value);
  }
}
