package controller;

import java.util.List;
import model.Admin;
import model.Item;
import model.Member;
import view.ConsoleUi;
import view.MenuUi;

/**
 * This is a class javadoc comment.
 * It takes the user input and run the selected option
 */
public class MainController {

  /**
   * Run the MainMenu.
   */
  public void run(Admin admin, ConsoleUi ui, MenuUi menu) {
    int choice = -1;
    while (choice != 0) {
      try {
        ui.printCurrentDay(admin);
        menu.printMainMenu();
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.printExiting();
            return;
          case 1:
            memberMenu(admin, ui, menu);
            break;
          case 2:
            itemMenu(admin, ui, menu);
            break;
          case 3:
            contractMenu(admin, ui, menu);
            break;
          case 4:
            advanceDay(admin, ui, menu);
            break;
          default:
            ui.printInvalidChoice();
            break;
        }
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }
  }

  /**
   * Advance the day.
   *
   * @param admin the admin.
   * @param ui    the console ui.
   */
  public void advanceDay(Admin admin, ConsoleUi ui, MenuUi menu) {
    int choice  = -1;
    while (choice != 0) {
      try {
        ui.printCurrentDay(admin);
        menu.printAdvanceDayMenu();
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.printBackToPrevMenu();
            return;
          case 1:
            // Advance day
            AdminController adminctrl = new AdminController();
            adminctrl.advanceDay(admin, ui);
            
            break;
          default:
            ui.printInvalidChoice();
            break;
        }
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }
  }

  /**
   * Run the member menu.
   *
   * @param admin the admin.
   * @param ui    the console ui
   */
  public void memberMenu(Admin admin, ConsoleUi ui, MenuUi menu) {

    int choice = -1;
    while (choice != 0) {
      try {
        menu.printMemberMenu();
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.printBackToPrevMenu();
            return;

          case 1:
            // List all members in a simple way
            ui.simpleListMember(admin.getMembers());
            manageMember(admin, ui, menu);
            break;

          case 2:
            // Create a member
            try {
              controller.AdminController adminctrl = new controller.AdminController();
              adminctrl.addNewMember(admin, ui);
            } catch (Exception e) {
              ui.printError();
              memberMenu(admin, ui, menu);
            }
            break;

          case 3:
            ui.verboseListMember(admin.getMembers());
            break;

          default:
            ui.printInvalidChoice();
            break;
        }
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }
  }

  /**
   * Manage the selected member.
   */
  public void manageMember(Admin admin, ConsoleUi ui, MenuUi menu) {
    int choice = -1;
    while (choice != 0) {
      try {
        menu.manageMemberMenu();
        choice = menu.getChoice();

        switch (choice) {

          case 0:
            ui.printBackToPrevMenu();
            return;

          case 1:
            // Look at a members full information
            memberFullinfo(admin, ui);
            break;

          case 2:
            // Change a member's information
            Member member = ui.selectMember(admin.getMembers());

            if (member == null) {
              ui.printError();
              break;
            }

            AdminController adminctrl = new AdminController();
            adminctrl.updateMemberInfo(admin, member, ui);

            break;

          case 3:
            // Delete a member
            Member membertodelete = ui.selectMember(admin.getMembers());
            if (membertodelete == null) {
              ui.printError();
              break;
            }
            admin.removeMember(membertodelete);
            break;

          default:
            ui.printInvalidChoice();
            break;
        }
      } catch (NumberFormatException e) {
        ui.printError();
        choice = -1;
      }
    }
  }


  private void memberFullinfo(Admin admin, ConsoleUi ui) {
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

    int choice = -1;
    while (choice != 0) {
      try {
        menu.printItemMenu();
        choice = menu.getChoice();
        switch (choice) {

          case 0:
            ui.printBackToPrevMenu();
            break;

          case 1:
            ui.listMemberItems(admin);
            break;

          case 2:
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

          case 3:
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

          case 4:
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
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }

  }

  /**
   * The Contract Menu.
   *
   * @param admin the admin.
   * @param ui    the console Ui.
   * @param menu  the menu ui.
   */
  public void contractMenu(Admin admin, ConsoleUi ui, MenuUi menu) {

    int choice = -1;
    while (choice != 0) {

      try {
        ui.printCurrentDay(admin);
        menu.printContractMenu();
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.printBackToPrevMenu();
            return;

          case 1:
            // create a contract
            ContractController ctr = new ContractController();
            ctr.newContract(admin, ui);

            break;

          default:
            ui.printInvalidChoice();
            break;
        }
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }
  }
}
