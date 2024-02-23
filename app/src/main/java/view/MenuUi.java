package view;

import java.util.Scanner;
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
public class MenuUi implements View {
  Scanner scan = new Scanner(System.in, "UTF-8");

  private String getChoice() {
    return scan.nextLine();
  }

  /**
   * Get the choice from the user.
   */
  public MainMenuInput getMainMenuChoice() {
    return MainMenuInput.fromString(getChoice());
  }

  public AdvanceDayInput getAdvanceDayMenuChoice() {
    return AdvanceDayInput.fromString(getChoice());
  }

  public MemberUserInput getMemberUserMenuChoice() {
    return MemberUserInput.fromString(getChoice());
  }

  public ItemUserInput getItemMenuChoice() {
    return ItemUserInput.fromString(getChoice());
  }

  public ManageMemberUserInput getManageMemberUserMenuChoice() {
    return ManageMemberUserInput.fromString(getChoice());
  }

  public ContractMenuUserInput getContractMenuUserInput() {
    return ContractMenuUserInput.fromString(getChoice());
  }

  /**
   * This is a Method Javadoc comment.
   * it prints the member Menu
   */
  public void printMemberMenu() {
    //clear();
    System.out.println();
    System.out.println("============ Member Menu ==============");
    System.out.println(MemberUserInput.LIST_MEMBERS + " - List all Members in a simple way");
    System.out.println(MemberUserInput.CREATE_MEMBER + " - Create a member");
    System.out.println(MemberUserInput.LIST_MEMBERS_DETAIL + " - List all members in a verbose way");
    System.out.println(MemberUserInput.CANCEL + " - Return to Main Menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }

  /**
   * Manage the selected member.
   */
  public void manageMemberMenu() {
    //clear();
    System.out.println();
    System.out.println("=========== Manage the member ===========");
    System.out.println("[1] - Look at a members full information");
    System.out.println("[2] - Change a member's information");
    System.out.println("[3] - Delete a member.");
    System.out.println("[0] - Return to member menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }


  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  public void printMainMenu() {
    //clear();
    System.out.println();
    System.out.println("====== Main Menu ======");
    System.out.println("[1] - Member Menu");
    System.out.println("[2] - Item Menu");
    System.out.println("[3] - Contract Menu");
    System.out.println("[4] - Advanced time");
    System.out.println("[0] - Exit");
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
    System.out.println("[1] - View item information");
    System.out.println("[2] - Create an item");
    System.out.println("[3] - Change Item information");
    System.out.println("[4] - Delete Item");
    System.out.println("[0] - Return to main menu");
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
    System.out.println("[1] - Create Contract!");
    System.out.println("[0] - return to main menu");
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
    System.out.println("[1] - Advance by 1 day");
    System.out.println("[0] - return to main menu");
    System.out.println();
    System.out.print("Enter your choice: ");
  }
}
