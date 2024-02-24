package view;

import view.enums.AdvanceDayInput;
import view.enums.ContractMenuUserInput;
import view.enums.ItemUserInput;
import view.enums.MainMenuInput;
import view.enums.ManageMemberUserInput;
import view.enums.MemberUserInput;

/**
 * This is a class Javadoc comment.
 * It prints the differents Menu to manage the lending system.
 */
public class SwedishMenuUi implements MenuUi {

  public MainMenuInput getMainMenuChoice() {
    return MainMenuInput.fromSwedishChoice(getChoice());
  }

  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  public void printMainMenu() {
    System.out.println();
    System.out.println("====== Huvudmeny ======");
    System.out.println(MainMenuInput.MEMBER_MENU.getSwedishValue() + " - Medlemsmeny");
    System.out.println(MainMenuInput.ITEM_MENU.getSwedishValue() + " - Objektmeny");
    System.out.println(MainMenuInput.CONTRACT_MENU.getSwedishValue() + " - Kontraktsmeny");
    System.out.println(MainMenuInput.ADVANCE_DAY.getSwedishValue() + " - Avancerad tid");
    System.out.println(MainMenuInput.QUIT.getSwedishValue() + " - Utgång");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }

  /**
   * Manage member menu.
   */
  public void manageMemberMenu() {
    System.out.println();
    System.out.println("=========== Hantera medlemmen ===========");
    System.out.println(ManageMemberUserInput.MEMBER_FULL_INFO.getValue()
        + " - Titta på en medlem fullständig information");
    System.out.println(ManageMemberUserInput.UPDATE_MEMBER_INFO.getValue() + " - Ändra en medlems information");
    System.out.println(ManageMemberUserInput.DELETE_MEMBER.getValue() + " - Ta bort en medlem");
    System.out.println(ManageMemberUserInput.RETURN.getValue() + " - Återgå till medlemsmenyn");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }

  /**
   * This is a method Javadoc comment.
   * It prints the Item menu.
   */
  public void printItemMenu() {
    //clear();
    System.out.println();
    System.out.println("========= Objektmeny =========");
    System.out.println(ItemUserInput.LIST_ITEMS.getValue() + " - Visa artikelinformation");
    System.out.println(ItemUserInput.CREATE_ITEM.getValue() + " - Skapa ett objekt");
    System.out.println(ItemUserInput.CHANGE_ITEM_INFO.getValue() + " - Ändra artikelinformation");
    System.out.println(ItemUserInput.DELETE_ITEM.getValue() + " - Radera sak");
    System.out.println(ItemUserInput.PREV_MENU.getValue() + " - Återgå till huvudmenyn");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }

  /**
   * Print the contract Menu.
   */
  public void printContractMenu() {
    //clear();
    System.out.println();
    System.out.println("====== Kontraktsmeny ======");
    System.out.println(ContractMenuUserInput.CREATE_CONTRACT.getValue() + " - Skapa kontrakt!");
    System.out.println(ContractMenuUserInput.PREV_MENU.getValue() + " - gå tillbaka till huvudmenyn");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }


  /**
   * Print the advance day Menu.
   */
  public void printAdvanceDayMenu() {
    //clear();
    System.out.println();
    System.out.println("====== Dagens förhandsmeny ======");
    System.out.println(AdvanceDayInput.ADVANCE_DAY.getValue() + " - Förskott med 1 dag");
    System.out.println(AdvanceDayInput.PREV_MENU.getValue() + " - gå tillbaka till huvudmenyn");
    System.out.println();
    System.out.print("Ange ditt val: ");
  }

  /**
   * This is a Method Javadoc comment.
   * it prints the member Menu
   */
  public void printMemberMenu() {
    //clear();
    System.out.println();
    System.out.println("============ Medlemsmeny ==============");
    System.out.println(MemberUserInput.LIST_MEMBERS.getValue() + " - Lista alla medlemmar på ett enkelt sätt");
    System.out.println(MemberUserInput.CREATE_MEMBER.getValue() + " - Skapa en medlem");
    System.out.println(MemberUserInput.LIST_MEMBERS_DETAIL.getValue()
        + " - Lista alla medlemmar på ett utförligt sätt");
    System.out.println(MemberUserInput.CANCEL.getValue() + " - Återgå till huvudmenyn");
    System.out.println();
    System.out.print("Ange ditt val: ");
    System.out.println();
  }

  private String getChoice() {
    return scan.nextLine();
  }
}
