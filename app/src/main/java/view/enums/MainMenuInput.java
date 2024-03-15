package view.enums;

/**
 * enum for menu options.
 */
public enum MainMenuInput {
  MEMBER_MENU(1, "A"),
  ITEM_MENU(2, "B"),
  CONTRACT_MENU(3, "C"),
  ADVANCE_DAY(4, "D"),
  QUIT(0, "X");

  private int englishValue;
  private String swedishValue;

  MainMenuInput(int englishValue, String swedishValue) {
    this.englishValue = englishValue;
    this.swedishValue = swedishValue;
  }

  public int getEnglishValue() {
    return englishValue;
  }

  public String getSwedishValue() {
    return  swedishValue;
  }

  /**
   * Checking Input for english.
   *
   * @param inputChar input value
   * @return char
   */
  public static MainMenuInput fromEnglishChoice(int inputChar) {
    for (MainMenuInput input : values()) {
      if (input.getEnglishValue() == inputChar) {
        return input;
      }
    }
    throw new IllegalArgumentException("Invalid input: " + inputChar);
  }

  /**
   * Checking Input for swedish.
   *
   * @param inputChar input value
   * @return char
   */
  public static MainMenuInput fromSwedishChoice(String inputChar) {
    for (MainMenuInput input : values()) {
      if (input.getSwedishValue().equals(inputChar)) {
        return input;
      }
    }
    throw new IllegalArgumentException("Felaktig input: " + inputChar);
  }
}
