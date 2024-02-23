package view;

import view.enums.MainMenuInput;

/**
 * This is a class Javadoc comment.
 * It prints the differents Menu to manage the lending system.
 */
public class SwedishMenuUi implements MenuView {


  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  public void printMainMenu() {
    System.out.println();
    System.out.println("====== Huvudmeny ======");
    System.out.println(MainMenuInput.MEMBER_MENU.getValue() + " - Medlemsmeny");
    System.out.println(MainMenuInput.ITEM_MENU.getValue() + " - Objektmeny");
    System.out.println(MainMenuInput.CONTRACT_MENU.getValue() + " - Kontraktsmeny");
    System.out.println(MainMenuInput.ADVANCE_DAY.getValue() + " - Avancerad tid");
    System.out.println(MainMenuInput.QUIT.getValue() + " - Utgång");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }
}
