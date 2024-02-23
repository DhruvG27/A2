package view.enums;

/**
 * enum for menu options.
 */
public enum MemberUserInput {
  LIST_MEMBERS(1),
  CREATE_MEMBER(2),
  LIST_MEMBERS_DETAIL(3),
  CANCEL(0);

  private int value;

  MemberUserInput(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }

  /**
   * Checking Inout.
   *
   * @param inputValue input value
   * @return int
   */
  public static MemberUserInput fromValue(int inputValue) {
    for (MemberUserInput input : values()) {
      if (input.getValue() == inputValue) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputValue);
  }
}
