package view;

import java.util.Scanner;
import view.enums.AdvanceDayInput;
import view.enums.ContractMenuUserInput;
import view.enums.ItemUserInput;
import view.enums.MainMenuInput;
import view.enums.ManageMemberUserInput;
import view.enums.MemberUserInput;

/**
 * Encapsulates the generic view functionality.
 * The view has a default language english, which can be overriden with specific languages
 */
public interface MenuUi {
  Scanner scan = new Scanner(System.in);

  MainMenuInput getMainMenuChoice();

  default AdvanceDayInput getAdvanceDayMenuChoice() {
    return AdvanceDayInput.fromValue(getChoice());
  }

  default MemberUserInput getMemberUserMenuChoice() {
    return MemberUserInput.fromValue(getChoice());
  }

  default ItemUserInput getItemMenuChoice() {
    return ItemUserInput.fromValue(getChoice());
  }

  default ManageMemberUserInput getManageMemberUserMenuChoice() {
    return ManageMemberUserInput.fromValue(getChoice());
  }

  default ContractMenuUserInput getContractMenuUserInput() {
    return ContractMenuUserInput.fromValue(getChoice());
  }

  private int getChoice() {
    return scan.nextInt();
  }

  /**
   * Manage the selected member.
   */
  void manageMemberMenu();


  /**
   * This is a Method Javadoc comment.
   * It prints the Main Menu
   */
  void printMainMenu();

  /**
   * This is a method Javadoc comment.
   * It prints the Item menu.
   */
  void printItemMenu();

  /**
   * Print the contract Menu.
   */
  void printContractMenu();


  /**
   * Print the advance day Menu.
   */
  void printAdvanceDayMenu();

  /**
   * This is a Method Javadoc comment.
   * it prints the member Menu
   */
  void printMemberMenu();
}
