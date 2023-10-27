package view;

import java.util.Scanner;
import model.Member;

/**
 * This is a class Javadoc comment.
 * It prints the differents Menu to manage the lending system.
 */
public class MenuUi {

  Scanner scan = new Scanner(System.in, "UTF-8");

  /**
   * Get the choice from the user.
   */
  public int getChoice() {
    String out = scan.nextLine();
    int number = Integer.parseInt(out);
    return number;
  }

  /**
   * Get login choice from the user.
   */
  public String getInput() {
    return scan.nextLine();
  }


  /*private void clear() {
    System.out.print("Press enter to continue...");
    scan.nextLine();
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }*/


  /**
   * This is a Method Javadoc comment.
   * it prints the member Menu
   */
  public void printMemberMenu(Member member) {
    //clear();
    System.out.println();
    System.out.println("============ Member Menu ==============");
    System.out.println("[1] - List all Members in a simple way");
    if (member != null) {
      System.out.println("[2] - Create a member");
    }
    System.out.println("[3] - List all members in a verbose way");
    System.out.println("[0] - Return to Main Menu");
    System.out.print("Enter your choice: ");
  }

  /**
   * Manage the selected member.
   */
  public void manageMemberMenu(Member member) {
    //clear();
    System.out.println();
    System.out.println("=========== Manage the member ===========");
    System.out.println("[1] - Look at a members full information");
    if (member != null) {
      System.out.println("[2] - Change a member's information");
      System.out.println("[3] - Delete a member.");
    }
    System.out.println("[0] - Return to member menu");
    System.out.print("Enter your choice: ");
  }


  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  public void printMainMenu(Member loggedInUser) {
    //clear();
    System.out.println();
    System.out.println("====== Main Menu ======");
    System.out.println("[1] - Member Menu");
    System.out.println("[2] - Item Menu");
    if (loggedInUser != null) {
      System.out.println("[3] - Contract Menu");
      System.out.println("[4] - Advanced time");
    }
    System.out.println("[0] - Exit");
    System.out.print("Enter your choice: ");
  }

  /**
   * This is a method Javadoc comment.
   * It prints the Item menu.
   */
  public void printItemMenu(Member loggedInMember) {
    //clear();
    System.out.println();
    System.out.println("========= Item Menu =========");
    System.out.println("[1] - View item information");
    if (loggedInMember != null) {
      System.out.println("[2] - Create an item");
      System.out.println("[3] - Change Item information");
      System.out.println("[4] - Delete Item");
    }
    System.out.println("[0] - Return to main menu");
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
    System.out.print("Enter your choice: ");
  }
}
