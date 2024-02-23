package view.enums;

/**
 * enum for menu options.
 */
public enum ManageMemberUserInput {
  MEMBER_FULL_INFO("1"),
  CANCEL("0"),
  UPDATE_MEMBER_INFO("2"),
  DELETE_MEMBER("3"), RETURN("0");

  private String value;

  ManageMemberUserInput(String value) {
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
  public static ManageMemberUserInput fromString(String inputChar) {
    for (ManageMemberUserInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
