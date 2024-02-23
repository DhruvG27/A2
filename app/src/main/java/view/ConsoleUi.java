package view;

import com.google.common.base.Utf8;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Admin;
import model.Category;
import model.Contract;
import model.Item;
import model.Member;
import view.enums.MemberUserInput;

/**
 * The class for the console user interface.
 */
public class ConsoleUi {

  Scanner scan = new Scanner(System.in, "UTF-8");

  public ConsoleUi() {
  }

  public void print(String message) {
    System.out.println(message);
  }

  public void input(String message) {
    System.out.print(message);
  }

  private String getInput() {
    return scan.nextLine();
  }

  /**
   * This is a method Javadoc comment.
   * Get the choice from the user.
   *
   * @return the choice.
   */
  public int getIntInput() {
    while (true) {
      try {
        String input = getInput();

        if (input.isEmpty()) {
          return 0;
        } else if (Utf8.isWellFormed(input.getBytes(Charset.forName("UTF-8")))) {

          int number = Integer.parseInt(input);

          if (number >= 0) {
            return number;
          } else {
            print("Invalid input, enter a positive number!");
          }
        } else {
          print("Invalid input, enter a number!");
        }
      } catch (Exception e) {
        print("Invalid input, enter a number!");
      }
    }
  }

  /**
   * This is a method Javadoc comment.
   * Get the choice from the user.
   *
   * @param prompt the prompt message.
   * @return the choice.
   */
  public String getStringInput(String prompt) {
    while (true) {
      print(prompt);
      String input = getInput();
      if (Utf8.isWellFormed(input.getBytes(Charset.forName("UTF-8"))) || input.isEmpty()) {
        return input;
      } else {
        print("Invalid input, enter a string!");
      }
    }
  }

  public void printAddMember() {
    print("\nThe Members:");
  }

  public void printError() {
    print("Cancelling...");
  }

  private void printMember(Member m, String message) {
    print(m.getName() + ", " + m.getEmail() + ", "
        + m.getPhone() + message);
  }

  public void printMemberAdded(Member m) {
    printMember(m, " added");
  }

  public void printMemberAddMemberFailed(Member m) {
    printMember(m, " Not added");
    print("");
  }

  /**
   * This is a method javadoc comment
   * it prints a member full information.
   */
  public void printMemberFullInfo(Member m) {
    if (m != null) {
      print(m.getName() + ", " + m.getEmail() + ", " + m.getMemberId() + ", Phone: "
          + m.getPhone() + ", Balance: " + m.getBalance() + ", created: " + m.getCreation());
    }
  }

  /**
   * Print all the members in a simple way.
   *
   * @param members the list of members.
   */
  public void simpleListMember(List<Member> members) {
    print("\nList members in a simple way:");
    for (Member member : members) {
      print(member.getName() + ", " + member.getEmail() + ", Balance: "
          + member.getBalance() + ", Number of Items: " + member.getItems().size());
    }
    print("");
  }

  /**
   * Print the member name.
   *
   * @param m the member.
   */
  public void printMemberName(Member m) {
    print(m.getName());
  }

  /**
   * This is a method Javadoc comment.
   * Select a member from the list.
   *
   * @param members the list of members.
   * @return the selected member.
   */
  public Member selectMember(List<Member> members) {
    while (true) {
      print("Choose a member: ");
      for (int i = 0; i < members.size(); i++) {
        print("[" + (i + 1) + "] - " + members.get(i).getName());
      }
      print("[0] - Cancel");
      input("Enter your choice: ");
      String choice = getInput();
      try {
        int index = Integer.parseInt(choice) - 1;
        if (index == -1) {
          return null;
        } else if (index >= 0 && index < members.size()) {
          return members.get(index);
        } else {
          print("Invalid choice, try again!");
        }
      } catch (Exception e) {
        print("Invalid input, enter a number!");
      }
    }
  }

  /**
   * method for selecting item when member has already been selected.
   *
   * @param member the member
   * @return the selected item
   */
  public Item selectItem(Member member) {

    while (true) {
      if (member != null) {
        if (member.getItems() == null || member.getItems().isEmpty()) {
          print(member.getName() + " does not have any items listed");
          return null;
        } else {

          print("Select an item for the member " + member.getName());

          for (int i = 0; i < member.getItems().size(); i++) {
            print("[" + (i + 1) + "] - " + member.getItems().get(i).getName());
          }

          print(MemberUserInput.CANCEL + " - Cancel");

          input("Enter your choice: ");

          String choice = getInput();

          try {
            int index = Integer.parseInt(choice) - 1;
            if (index == -1) {
              return null;
            } else if (index >= 0 && index < member.getItems().size()) {
              return member.getItems().get(index);
            } else {
              print("Invalid choice, try again!");
            }
          } catch (Exception e) {
            print("Invalid input, enter a number!");
          }
        }

      } else {
        print("No member selected");
        return null;
      }

    }
  }

  /**
   * This is a method Javadoc comment.
   * Lists the member's detail in a verbose way.
   *
   * @param members the member who are being listed
   */
  public void verboseListMember(Iterable<Member> members) {
    print("\nList members in a verbose way");
    for (Member m : members) {
      print(m.getName() + ", " + m.getEmail());
      if (!m.getItems().isEmpty()) {
        print("Items:");
        for (Item i : m.getItems()) {
          if (true) {
            print("- " + i.getName());
          }

        }
        printBorrowedItem(m);
        print("");
      } else {
        print("**No item owned!**");
        print("");
      }

    }

  }

  private void printBorrowedItem(Member owner) {
    for (Contract c : owner.getContracts()) {
      Item borrowedItem = c.getItem();
      Member borrower = c.getBorrower();
      print("- " + borrowedItem.getName());
      print("  -- Borrowed by " + borrower.getName());
      print("  -- From " + c.getStart() + " to " + c.getEnd());
    }
  }

  /**
   * Print the Item full information.
   *
   * @param i the item
   */
  private void printItemFullInfo(Item i) {
    print("");
    print("Name:" + i.getName());
    print("Lending cost: " + i.getPrice());
    print("Created: " + i.getCreation());
    print("Category: " + i.getCategory());
    print("Short Description: " + i.getDescription());
    print("Owner: " + i.getOwner().getName());
    print("Contracts: ");
    for (Contract c : i.getContracts()) {
      print(" -lent to: " + c.getBorrower().getName());
      print(" -From: " + c.getStart() + " to " + c.getEnd());
    }

  }

  /**
   * This is a class Javadoc comment.
   *
   * @return the created Member.
   */
  public Member printCreateMember(Admin admin) {
    print("Create a new member");
    input("Enter the member name: ");
    String name = getInput();
    input("Enter the member email: ");
    String email = getInput();
    input("Enter the phone: ");
    String phone = getInput();

    ArrayList<Item> items = new ArrayList<>();
    ArrayList<Contract> contracts = new ArrayList<>();
    Member member = new Member(name, email, phone, 0, items, contracts, admin.getDay(), admin.generateId());
    print("Member " + name + " added!");
    return member;
  }

  /**
   * This is a method Javadoc comment.
   * Print the list of items.
   *
   * @param admin the admin.
   */
  public void listMemberItems(Admin admin) {
    List<Member> members = admin.getMembers();
    for (Member m : members) {
      for (Item i : m.getItems()) {
        printItemFullInfo(i);
      }
    }

  }

  /**
   * This is a method Javadoc comment.
   * Add the member to the ArrayList of Members
   *
   * @return the arraylist of members.
   */
  public List<Member> hardcode() {

    Admin admin = new Admin();

    Member john = new Member("John", "john@gmail", "0721234567", 2500,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item car = new Item("Volvo", 10, Category.VEHICLE, "Like new", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(car);
    Item ps = new Item("Play Station", 20, Category.TOY, "Used", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(ps);
    Item bicycle = new Item("Bicyle", 5, Category.SPORT, "New", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(bicycle);

    Member jane = new Member("Jane", "jane@gmail", "071123456", 3000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item motorcycle = new Item("Motorcycle", 10, Category.VEHICLE,
        "Like new", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(motorcycle);
    Item xbox = new Item("Xbox", 20, Category.TOY, "Used", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(xbox);
    Item tennis = new Item("Tennis", 5, Category.SPORT, "New", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(tennis);

    Member mark = new Member("Mark", "mark@gmail", "071123457", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item boat = new Item("Boat", 10, Category.VEHICLE, "Like new", mark, new ArrayList<Contract>(), admin.getDay());
    mark.addItem(boat);
    Item football = new Item("Football", 5, Category.SPORT, "New", mark, new ArrayList<Contract>(), admin.getDay());
    mark.addItem(football);

    Member bob = new Member("Bob", "bob@gmail", "073120057", 1000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item truck = new Item("Truck", 10, Category.VEHICLE, "Like new", bob, new ArrayList<Contract>(), admin.getDay());
    bob.addItem(truck);
    Item playstation = new Item("Playstation", 5, Category.TOY, "Used", bob, new ArrayList<Contract>(), admin.getDay());
    bob.addItem(playstation);
    Item basketball = new Item("Basketball", 7, Category.SPORT, "New", bob, new ArrayList<Contract>(), admin.getDay());
    bob.addItem(basketball);

    Contract c1 = new Contract(110, 112, john, jane, ps, admin.getDay());
    john.addContract(c1);
    ps.addContract(c1);

    Contract c2 = new Contract(190, 225, john, mark, bicycle, admin.getDay());
    john.addContract(c2);
    bicycle.addContract(c2);

    Member alice = new Member("Alice", "alice@gmail.com", "071120057", 999999999,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());

    admin.addMember(john);
    admin.addMember(bob);
    admin.addMember(alice);
    admin.addMember(mark);
    admin.addMember(jane);

    return admin.getMembers();
  }

  /**
   * This method to choose a category choice and returns the corresponding
   * Category enum value.
   *
   * @return the Category enum value corresponding to the user's choice
   */
  public Category getCategoryInput() {
    while (true) {
      print("Choose a category:");
      print("1 - Tool");
      print("2 - Vehicle");
      print("3 - Game");
      print("4 - Toy");
      print("5 - Sport");
      print("6 - Other");
      input("Enter your choice: ");
      String choice = getInput();
      try {
        int index = Integer.parseInt(choice);
        switch (index) {
          case 1:
            return Category.TOOL;
          case 2:
            return Category.VEHICLE;
          case 3:
            return Category.GAME;
          case 4:
            return Category.TOY;
          case 5:
            return Category.SPORT;
          case 6:
            return Category.OTHER;
          default:
            break;
        }
      } catch (Exception e) {
        print("Invalid input, enter a number!");
        return null;
      }
    }
  }

  /**
   * Print the current day.
   *
   * @param admin the admin.
   */
  public void printCurrentDay(Admin admin) {
    print("** Current day: " + admin.getDay() + " **");

  }

  public void printExiting() {
    System.out.println("Exiting...");
  }

  public void printInvalidChoice() {
    System.out.println("Invalid choice");
  }

  public void printBackToPrevMenu() {
    System.out.println("Going back to previous menu...");
  }

  public String getPhone() {
    print("Enter the phone number: ");
    return getInput();
  }

  public String getEmail() {
    print("Enter the email: ");
    return getInput();
  }

  public String getName() {
    print("Enter the name: ");
    return getInput();
  }

  public int getPrice() {
    print("Enter the price: ");
    return getIntInput();
  }

  public String getDescription() {
    print("Enter the description: ");
    return getInput();
  }

  public Category getCategory() {
    print("Enter the category: ");
    return getCategoryInput();
  }

  public void printNoItem() {
    print("No item found");
  }

  public void printStart() {
    print("Enter the start date: ");
  }

  public void printEnd() {
    print("Enter the end date: ");
  }

  public void printCantStartContract() {
    print("You can't start the contract before the current day.");
  }

  public void contractCreated() {
    print("Contract created!");
    print("");
  }

  public void itemNotAvailable(String name) {
    print("Item is not available.");
  }

  public void insuficientFunds() {
    print("Insufficient funds.");
  }

  public void printSelectOwner() {
    print("Select the owner of the item: ");
  }

  public void printItemCreated() {
    print("Item created!");
  }

  public void printSelectBorrower() {
    print("Select the borrower of the item: ");
  }
}
