package controller;

import static view.enums.AdvanceDayInput.ADVANCE_DAY;
import static view.enums.ManageMemberUserInput.RETURN;

import java.util.List;
import model.Admin;
import model.Item;
import model.Member;
import view.ConsoleUi;
import view.MenuUi;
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
  public void run(Admin admin, ConsoleUi ui, MenuUi menu) {
    ui.printCurrentDay(admin);
    menu.printMainMenu();
    MainMenuInput choice;
    while ((choice = menu.getMainMenuChoice()) != MainMenuInput.QUIT) {
      switch (choice) {
        case PRINT:
          ui.printExiting();
          return;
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
        default:
          ui.printInvalidChoice();
          break;
      }
      ui.printCurrentDay(admin);
      menu.printMainMenu();
    }
  }

  /**
   * Advance the day.
   *
   * @param admin the admin.
   * @param ui    the console ui.
   */
  public void advanceDay(Admin admin, ConsoleUi ui, MenuUi menu) {
    AdvanceDayInput choice;
    while ((choice = menu.getAdvanceDayMenuChoice()) != AdvanceDayInput.PREV_MENU) {
      ui.printCurrentDay(admin);
      menu.printAdvanceDayMenu();
      if (ADVANCE_DAY.equals(choice)) {
        // Advance day
        AdminController adminctrl = new AdminController();
        adminctrl.advanceDay(admin, ui);
      } else {
        ui.printInvalidChoice();
      }
    }
    ui.printBackToPrevMenu();
  }

  /**
   * Run the member menu.
   *
   * @param admin the admin.
   * @param ui    the console ui
   */
  public void memberMenu(Admin admin, ConsoleUi ui, MenuUi menu) {
    MemberUserInput choice;
    while ((choice = menu.getMemberUserMenuChoice()) != MemberUserInput.CANCEL) {
      menu.printMemberMenu();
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

        default:
          ui.printInvalidChoice();
          break;
      }
    }
    ui.printBackToPrevMenu();
  }

  /**
   * Manage the selected member.
   */
  public void manageMember(Admin admin, ConsoleUi ui, MenuUi menu) {
    ManageMemberUserInput choice;
    while ((choice = menu.getManageMemberUserMenuChoice()) != RETURN) {
      menu.manageMemberMenu();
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

        default:
          ui.printInvalidChoice();
          break;
      }
    }
    ui.printBackToPrevMenu();
  }


  private void memberFullInfo(Admin admin, ConsoleUi ui) {
    List<Member> members = admin.getMembers();
    Member member = ui.selectMember(members);
    while (true) {
      try {
        ui.printMemberFullInfo(member);
        break;
      } catch (IllegalArgumentException e) {
        ui.printError();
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
  public void itemMenu(Admin admin, ConsoleUi ui, MenuUi menu) {
    ItemUserInput choice;
    while ((choice = menu.getItemMenuChoice()) != ItemUserInput.PREV_MENU) {
      menu.printItemMenu();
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

            MemberController mmbrctrl = new MemberController();
            Member member = ui.selectMember(admin.getMembers());
            if (member == null) {
              break;
            }
            Item item = ui.selectItem(member);
            if (item == null) {
              break;
            }
            mmbrctrl.updateItemInfo(item, ui);

          } catch (Exception e) {
            ui.printError();
            itemMenu(admin, ui, menu);
          }
          break;
        case DELETE_ITEM:
          // Delete item
          MemberController mmbrctrl = new MemberController();
          Member member = ui.selectMember(admin.getMembers());
          if (member == null) {
            break;
          }
          Item item = ui.selectItem(member);
          mmbrctrl.removeItem(admin, member, item, ui);

          break;
        default:
          ui.printInvalidChoice();
          break;
      }

    }
    ui.printBackToPrevMenu();
  }

  /**
   * The Contract Menu.
   *
   * @param admin the admin.
   * @param ui    the console Ui.
   * @param menu  the menu ui.
   */
  public void contractMenu(Admin admin, ConsoleUi ui, MenuUi menu) {
    ContractMenuUserInput choice;
    while ((choice = menu.getContractMenuUserInput()) != ContractMenuUserInput.PREV_MENU) {
      ui.printCurrentDay(admin);
      menu.printContractMenu();
      if (choice == ContractMenuUserInput.CREATE_CONTRACT) {
        // create a contract
        ContractController ctr = new ContractController();
        ctr.newContract(admin, ui);
      } else {
        ui.printInvalidChoice();
      }
    }
    ui.printBackToPrevMenu();
  }
}
