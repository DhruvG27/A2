package view;


import view.enums.MainMenuInput;

/**
 * Encapsulates the generic view functionality.
 */
interface View {
  MainMenuInput getMainMenuChoice();

  void printMemberMenu();

  void manageMemberMenu();

  void printMainMenu();

  void printItemMenu();

  void printContractMenu();

  void printAdvanceDayMenu();
}
