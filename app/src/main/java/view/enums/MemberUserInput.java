package view.enums;

/**
 * enum for menu options.
 */
public enum MemberUserInput {
  LIST_MEMBERS("1"),
  CREATE_MEMBER("2"),
  LIST_MEMBERS_DETAIL("3"),
  CANCEL("0");

  private String value;

  MemberUserInput(String value) {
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
  public static MemberUserInput fromString(String inputChar) {
    for (MemberUserInput input : values()) {
      if (input.getValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }
}
