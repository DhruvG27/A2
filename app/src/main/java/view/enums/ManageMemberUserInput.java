package view.enums;

/**
 * enum for menu options.
 */
public enum ManageMemberUserInput {
  MEMBER_FULL_INFO(1),
  UPDATE_MEMBER_INFO(2),
  DELETE_MEMBER(3),
  RETURN(0);

  private int value;

  ManageMemberUserInput(int value) {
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
  public static ManageMemberUserInput fromValue(int value) {
    for (ManageMemberUserInput input : values()) {
      if (input.getValue() == value) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + value);
  }
}
