package view.enums;

/**
 * enum for menu options.
 */
public enum ContractMenuUserInput {
  CREATE_CONTRACT("1"),
  PREV_MENU("0");

  private String value;

  ContractMenuUserInput(String value) {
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
  public static ContractMenuUserInput fromString(String inputChar) {
    for (ContractMenuUserInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
