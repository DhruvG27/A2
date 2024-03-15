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
public class EnglishMenuUi implements MenuUi {

  public MainMenuInput getMainMenuChoice() {
    return MainMenuInput.fromEnglishChoice(getChoice());
  }

  /**
   * Manage the selected member.
   */
  public void manageMemberMenu() {
    System.out.println();
    System.out.println("=========== Manage the member ===========");
    System.out.println(ManageMemberUserInput.MEMBER_FULL_INFO.getValue() + " - Look at a members full information");
    System.out.println(ManageMemberUserInput.UPDATE_MEMBER_INFO.getValue() + " - Change a member's information");
    System.out.println(ManageMemberUserInput.DELETE_MEMBER.getValue() + " - Delete a member.");
    System.out.println(ManageMemberUserInput.RETURN.getValue() + " - Return to member menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }


  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  public void printMainMenu() {
    System.out.println();
    System.out.println("====== Main Menu ======");
    System.out.println(MainMenuInput.MEMBER_MENU.getEnglishValue() + " - Member Menu");
    System.out.println(MainMenuInput.ITEM_MENU.getEnglishValue() + " - Item Menu");
    System.out.println(MainMenuInput.CONTRACT_MENU.getEnglishValue() + " - Contract Menu");
    System.out.println(MainMenuInput.ADVANCE_DAY.getEnglishValue() + " - Advanced time");
    System.out.println(MainMenuInput.QUIT.getEnglishValue() + " - Exit");
    System.out.println();
    System.out.print("Enter your choice: ");
  }

  /**
   * This is a method Javadoc comment.
   * It prints the Item menu.
   */
  public void printItemMenu() {
    //clear();
    System.out.println();
    System.out.println("========= Item Menu =========");
    System.out.println(ItemUserInput.LIST_ITEMS.getValue() + " - View item information");
    System.out.println(ItemUserInput.CREATE_ITEM.getValue() + " - Create an item");
    System.out.println(ItemUserInput.CHANGE_ITEM_INFO.getValue() + " - Change Item information");
    System.out.println(ItemUserInput.DELETE_ITEM.getValue() + " - Delete Item");
    System.out.println(ItemUserInput.PREV_MENU.getValue() + " - Return to main menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }

  /**
   * Print the contract Menu.
   */
  public void printContractMenu() {
    //clear();
    System.out.println();
    System.out.println("====== Contract Menu ======");
    System.out.println(ContractMenuUserInput.CREATE_CONTRACT.getValue() + " - Create Contract!");
    System.out.println(ContractMenuUserInput.PREV_MENU.getValue() + " - return to main menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }


  /**
   * Print the advance day Menu.
   */
  public void printAdvanceDayMenu() {
    //clear();
    System.out.println();
    System.out.println("====== Advance Day Menu ======");
    System.out.println(AdvanceDayInput.ADVANCE_DAY.getValue() + " - Advance by 1 day");
    System.out.println(AdvanceDayInput.PREV_MENU.getValue() + " - return to main menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }

  /**
   * This is a Method Javadoc comment.
   * it prints the member Menu
   */
  public void printMemberMenu() {
    //clear();
    System.out.println();
    System.out.println("============ Member Menu ==============");
    System.out.println(MemberUserInput.LIST_MEMBERS.getValue() + " - List all Members in a simple way");
    System.out.println(MemberUserInput.CREATE_MEMBER.getValue() + " - Create a member");
    System.out.println(MemberUserInput.LIST_MEMBERS_DETAIL.getValue() + " - List all members in a verbose way");
    System.out.println(MemberUserInput.CANCEL.getValue() + " - Return to Main Menu");
    System.out.println();
    System.out.print("Enter your choice: ");
    System.out.println();
  }

  private int getChoice() {
    return scan.nextInt();
  }
}
