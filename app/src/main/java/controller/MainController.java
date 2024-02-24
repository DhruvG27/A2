package controller;

import static view.enums.AdvanceDayInput.ADVANCE_DAY;
import static view.enums.ManageMemberUserInput.RETURN;

import java.util.List;
import model.Admin;
import model.Item;
import model.Member;
import view.ConsoleView;
import view.MenuView;
import view.enums.AdvanceDayInput;
import view.enums.ContractMenuUserInput;
import view.enums.ItemUserInput;
import view.enums.MainMenuInput;
import view.enums.ManageMemberUserInput;
import view.enums.MemberUserInput;

/**
 * This is a class javadoc comment.
 * It takes the user input and run the selected option
 */
public class MainController {

  /**
   * Run the MainMenu.
   */
  public void run(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      MainMenuInput choice;
      do {
        ui.printCurrentDay(admin);
        menu.printMainMenu();
        choice = menu.getMainMenuChoice();
        switch (choice) {
          case MEMBER_MENU:
            memberMenu(admin, ui, menu);
            break;
          case ITEM_MENU:
            itemMenu(admin, ui, menu);
            break;
          case CONTRACT_MENU:
            contractMenu(admin, ui, menu);
            break;
          case ADVANCE_DAY:
            advanceDay(admin, ui, menu);
            break;
          case QUIT:
            break;
          default:
            ui.printInvalidChoice();
            break;
        }
      } while (choice != MainMenuInput.QUIT);
      ui.printExiting();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }

  /**
   * Advance the day.
   *
   * @param admin the admin.
   * @param ui    the console ui.
   */
  public void advanceDay(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      AdvanceDayInput choice;
      do {
        ui.printCurrentDay(admin);
        menu.printAdvanceDayMenu();
        choice = menu.getAdvanceDayMenuChoice();
        if (ADVANCE_DAY.equals(choice)) {
          // Advance day
          AdminController adminController = new AdminController();
          adminController.advanceDay(admin, ui);
        }
      } while (choice != AdvanceDayInput.PREV_MENU);
      ui.printBackToPrevMenu();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }

  /**
   * Run the member menu.
   *
   * @param admin the admin.
   * @param ui    the console ui
   */
  public void memberMenu(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      MemberUserInput choice;
      do {
        menu.printMemberMenu();
        choice = menu.getMemberUserMenuChoice();
        try {
          switch (choice) {
            case LIST_MEMBERS:
              // List all members in a simple way
              ui.simpleListMember(admin.getMembers());
              manageMember(admin, ui, menu);
              break;

            case CREATE_MEMBER:
              // Create a member
              try {
                controller.AdminController adminctrl = new controller.AdminController();
                adminctrl.addNewMember(admin, ui);
              } catch (Exception e) {
                ui.printError();
                memberMenu(admin, ui, menu);
              }
              break;

            case LIST_MEMBERS_DETAIL:
              ui.verboseListMember(admin.getMembers());
              break;

            case CANCEL:
              break;

            default:
              ui.printInvalidChoice();
              break;
          }
        } catch (IllegalArgumentException e) {
          ui.printInvalidChoice();
        }
      } while (choice != MemberUserInput.CANCEL);
      ui.printBackToPrevMenu();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }

  /**
   * Manage the selected member.
   */
  public void manageMember(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      ManageMemberUserInput choice;
      do {
        menu.manageMemberMenu();
        choice = menu.getManageMemberUserMenuChoice();
        switch (choice) {
          case MEMBER_FULL_INFO:
            // Look at a members full information
            memberFullInfo(admin, ui);
            break;

          case UPDATE_MEMBER_INFO:
            // Change a member's information
            Member member = ui.selectMember(admin.getMembers());
            if (member == null) {
              ui.printError();
              break;
            }
            AdminController adminctrl = new AdminController();
            adminctrl.updateMemberInfo(admin, member, ui);
            break;

          case DELETE_MEMBER:
            // Delete a member
            Member memberToDelete = ui.selectMember(admin.getMembers());
            if (memberToDelete == null) {
              ui.printError();
              break;
            }
            admin.removeMember(memberToDelete);
            break;
          case RETURN:
            break;
          default:
            ui.printInvalidChoice();
            break;
        }
      } while (choice != RETURN);
      ui.printBackToPrevMenu();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }


  private void memberFullInfo(Admin admin, ConsoleView ui) {
    List<Member> members = admin.getMembers();
    Member member = ui.selectMember(members);
    while (true) {
      try {
        ui.printMemberFullInfo(member);
        break;
      } catch (Exception e) {
        ui.printError();
      }
    }

  }

  /**
   * Print the item Menu.
   *
   * @param admin the admin.
   * @param ui    the console ui.
   */
  public void itemMenu(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      ItemUserInput choice;
      do {
        menu.printItemMenu();
        choice = menu.getItemMenuChoice();
        switch (choice) {
          case LIST_ITEMS:
            ui.listMemberItems(admin);
            break;
          case CREATE_ITEM:
            try {
              MemberController mmbrctrl = new MemberController();
              Member member = ui.selectMember(admin.getMembers());
              if (member == null) {
                break;
              }
              mmbrctrl.addNewItem(admin, member, ui);
            } catch (Exception e) {
              ui.printError();
              itemMenu(admin, ui, menu);
            }
            break;
          case CHANGE_ITEM_INFO:
            // Change item information
            try {
              MemberController memberController = new MemberController();
              Member member = ui.selectMember(admin.getMembers());
              if (member == null) {
                break;
              }
              Item item = ui.selectItem(member);
              if (item == null) {
                break;
              }
              memberController.updateItemInfo(item, ui);
            } catch (Exception e) {
              ui.printError();
              itemMenu(admin, ui, menu);
            }
            break;
          case DELETE_ITEM:
            // Delete item
            MemberController memberController = new MemberController();
            Member member = ui.selectMember(admin.getMembers());
            if (member == null) {
              break;
            }
            Item item = ui.selectItem(member);
            memberController.removeItem(admin, member, item, ui);
            break;
          case PREV_MENU:
            break;
          default:
            ui.printInvalidChoice();
            break;
        }
      } while (choice != ItemUserInput.PREV_MENU);
      ui.printBackToPrevMenu();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }

  /**
   * The Contract Menu.
   *
   * @param admin the admin.
   * @param ui    the console Ui.
   * @param menu  the menu ui.
   */
  public void contractMenu(Admin admin, ConsoleView ui, MenuView menu) {
    try {
      ContractMenuUserInput choice;
      do {
        ui.printCurrentDay(admin);
        menu.printContractMenu();
        choice = menu.getContractMenuUserInput();
        if (choice == ContractMenuUserInput.CREATE_CONTRACT) {
          // create a contract
          ContractController ctr = new ContractController();
          ctr.newContract(admin, ui);
        } else {
          ui.printInvalidChoice();
        }
      } while (choice != ContractMenuUserInput.PREV_MENU);
      ui.printBackToPrevMenu();
    } catch (IllegalArgumentException e) {
      ui.printInvalidChoice();
    }
  }
}
