package controller;

import model.Admin;
import model.FileLoader;
import model.Item;
import model.Member;
import view.ConsoleUi;
import view.MenuUi;

import java.util.List;

/**
 * This is a class javadoc comment.
 * It takes the user input and run the selected option
 */
public class MainController {
  private FileLoader fileLoader;

  public MainController(FileLoader fileLoader) {
    this.fileLoader = fileLoader;
  }

  // MenuUi menu = new MenuUi();

  /**
   * Run the MainMenu.
   */
  public void run(Admin admin, ConsoleUi ui, MenuUi menu) {
    Member loggedInMember = null;

    System.out.println("Do you want to login? (y/n)");
    if (menu.getInput().equals("y")) {
      System.out.println("Please enter your username : ");
      String username = menu.getInput();
      System.out.println("Please enter your password : ");
      String password = menu.getInput();

      loggedInMember = admin.login(username, password);
      if (loggedInMember != null) {
        System.out.println("Welcome " + loggedInMember.getName());
      } else {
        System.out.println("Incorrect credentials. Please quit and try again");
      }
    }

    int choice = -1;
    while (choice != 0) {
      try {
        ui.printCurrentDay(admin);
        menu.printMainMenu(loggedInMember);
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.print("Exiting...");
            fileLoader.save(admin);
            return;
          case 1:
            memberMenu(admin, ui, menu, loggedInMember);
            break;
          case 2:
            itemMenu(admin, ui, menu, loggedInMember);
            break;
          case 3:
            contractMenu(admin, ui, menu);
            break;
          case 4:
            advanceDay(admin, ui, menu);
            break;
          default:
            ui.print("Invalid choice");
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
    int choice = -1;
    while (choice != 0) {
      try {
        ui.printCurrentDay(admin);
        menu.printAdvanceDayMenu();
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.print("Going back to main menu...");
            return;
          case 1:
            // Advance day
            ui.print("Advance day by 1");
            AdminController adminctrl = new AdminController(fileLoader);
            adminctrl.advanceDay(admin, ui);

            break;
          default:
            ui.print("Invalid choice");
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
   * @param admin  the admin.
   * @param ui     the console ui
   * @param member the logged in member
   */
  public void memberMenu(Admin admin, ConsoleUi ui, MenuUi menu, Member member) {

    int choice = -1;
    while (choice != 0) {
      try {
        menu.printMemberMenu(member);
        choice = menu.getChoice();
        switch (choice) {
          case 0:
            ui.print("Going back to main menu...");
            return;

          case 1:
            // List all members in a simple way
            ui.simpleListMember(admin.getMembers());
            manageMember(admin, ui, menu, member);
            break;

          case 2:
            // Create a member
            try {
              controller.AdminController adminctrl = new controller.AdminController(fileLoader);
              adminctrl.addNewMember(admin, ui);
            } catch (Exception e) {
              ui.printError();
              memberMenu(admin, ui, menu, member);
            }
            break;

          case 3:
            ui.print("\nList all members in a verbose way");
            ui.verboseListMember(admin.getMembers());
            break;

          default:
            ui.print("Invalid choice");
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
  public void manageMember(Admin admin, ConsoleUi ui, MenuUi menu, Member loggedInMember) {
    int choice = -1;
    while (choice != 0) {
      try {
        menu.manageMemberMenu(loggedInMember);
        choice = menu.getChoice();

        switch (choice) {

          case 0:
            ui.print("Going back to member menu...");
            return;

          case 1:
            // Look at a members full information
            memberFullinfo(admin, ui);
            break;

          case 2:
            // Change a member's information
            Member member = ui.selectMember(admin.getMembers(),
                "Choose a member to change their information");

            AdminController adminctrl = new AdminController(fileLoader);
            adminctrl.updateMemberInfo(admin, member, ui);

            break;

          case 3:
            // Delete a member
            ui.print("Delete a member.");
            Member membertodelete = ui.selectMember(admin.getMembers(),
                "Choose a member to delete");
            admin.removeMember(membertodelete);
            break;

          default:
            System.out.println("Invalid choice");
            break;
        }
      } catch (NumberFormatException e) {
        ui.printError();
        choice = -1;
      }
    }
  }

  // maybe in main controller
  private void memberFullinfo(Admin admin, ConsoleUi ui) {
    List<Member> members = admin.getMembers();
    Member member = ui.selectMember(members, "Choose a member for full information");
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
  public void itemMenu(Admin admin, ConsoleUi ui, MenuUi menu, Member loggedInMember) {

    int choice = -1;
    while (choice != 0) {
      try {
        menu.printItemMenu(loggedInMember);
        choice = menu.getChoice();
        switch (choice) {

          case 0:
            ui.print("Going back to main menu...");
            break;

          case 1:
            // view item information
            ui.print("View item information");
            ui.listMemberItems(admin);
            break;

          case 2:
            // Create an item
            ui.print("\nMember to create an item for: ");
            try {
              MemberController mmbrctrl = new MemberController();
              mmbrctrl.addNewItem(admin, ui.selectMember(admin.getMembers(),
                  "Choose the member to add the item"), ui);
            } catch (Exception e) {
              ui.printError();
              itemMenu(admin, ui, menu, loggedInMember);
            }
            break;

          case 3:
            // Change item information
            try {

              MemberController mmbrctrl = new MemberController();
              Member member = ui.selectMember(admin.getMembers(),
                  "Choose a member to change their item info: ");
              Item item = ui.selectItem(member, "Choose the item to edit: ");
              mmbrctrl.updateItemInfo(item, ui);

            } catch (Exception e) {
              ui.printError();
              itemMenu(admin, ui, menu, loggedInMember);
            }
            break;

          case 4:
            // Delete Item ** check if the item is in a contract first.
            ui.print("Delete Item");

            MemberController mmbrctrl = new MemberController();
            Member member = ui.selectMember(admin.getMembers(),
                "Choose a member to delete their item: ");
            Item item = ui.selectItem(member, "Choose the item to delete: ");
            mmbrctrl.removeItem(admin, member, item, ui);

            break;

          default:
            ui.print("Invalid choice");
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
            ui.print("Going back to main menu...");
            return;

          case 1:
            // create a contract
            ui.print("Create Contract!");

            ContractController ctr = new ContractController();
            ctr.newContract(admin, ui);

            break;

          default:
            ui.print("Invalid choice");
            break;
        }
      } catch (NumberFormatException e) {
        choice = -1;
      }
    }
  }
}
