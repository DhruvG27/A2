package view;

import com.google.common.base.Utf8;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.function.Function;
import model.Admin;
import model.Category;
import model.Contract;
import model.Item;
import model.Member;
import view.enums.Language;
import view.enums.MemberUserInput;

/**
 * Encapsulates the generic view functionality.
 * The view has a protected language english, which can be overriden with specific languages
 */
public abstract class AbstractConsoleUi {
  protected Scanner scan;
  protected ResourceBundle messages;

  /**
   * Constructor with language as parameter.
   *
   * @param language either english or swedish
   */
  public AbstractConsoleUi(Language language) {
    this.scan = new Scanner(System.in, "UTF-8");
    this.messages = ResourceBundle.getBundle("messages", Locale.forLanguageTag(language.getValue()));
  }

  protected void print(String message) {
    System.out.println(message);
  }

  public String getInput() {
    return scan.nextLine();
  }

  public void printError() {
    print(getMessage("error.message"));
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
            print(getMessage("invalid.input.message"));
          }
        } else {
          print(getMessage("invalid.input.message"));
        }
      } catch (Exception e) {
        print(getMessage("invalid.input.message"));
      }
    }
  }


  protected void printMembers(List<Member> members) {
    for (int i = 0; i < members.size(); i++) {
      print("[" + (i + 1) + "] - " + members.get(i).getName());
    }
  }


  protected void printItems(Member member) {
    for (int i = 0; i < member.getItems().size(); i++) {
      print("[" + (i + 1) + "] - " + member.getItems().get(i).getName());
    }
  }

  /**
   * This is a method Javadoc comment.
   * Lists the member's detail in a verbose way.
   *
   * @param members the member who are being listed
   */
  protected void verboseListMember(Iterable<Member> members, Function<Member, Void> printBorrowedItem,
                                   String itemsText, String noItemOwnedText) {
    for (Member m : members) {
      print(m.getName() + ", " + m.getEmail());
      if (!m.getItems().isEmpty()) {
        print(itemsText);
        for (Item i : m.getItems()) {
          print("- " + i.getName());
        }
        printBorrowedItem.apply(m);
        print("");
      } else {
        print(noItemOwnedText);
        print("");
      }

    }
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
      print(getMessage("select.member.message"));
      printMembers(members);
      print("[0] - " + getMessage("cancel.message"));
      System.out.print(getMessage("choice.prompt.message"));
      String choice = getInput();
      try {
        int index = Integer.parseInt(choice) - 1;
        if (index == -1) {
          return null;
        } else if (index >= 0 && index < members.size()) {
          return members.get(index);
        } else {
          print(getMessage("invalid.choice.message"));
        }
      } catch (NumberFormatException e) {
        print(getMessage("invalid.input.message"));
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
          print(member.getName() + getMessage("items.not.listed.message"));
          return null;
        } else {

          print(getMessage("select.item.message") + member.getName());
          printItems(member);
          print(MemberUserInput.CANCEL + " - " + getMessage("cancel.message"));
          System.out.print(getMessage("choice.prompt.message"));
          try {
            String choice = getInput();
            int index = Integer.parseInt(choice) - 1;
            if (index == -1) {
              return null;
            } else if (index >= 0 && index < member.getItems().size()) {
              return member.getItems().get(index);
            } else {
              print(getMessage("invalid.choice.message"));
            }
          } catch (Exception e) {
            print(getMessage("invalid.input.message"));
          }
        }
      } else {
        print(getMessage("no.member.message"));
        return null;
      }
    }
  }

  /**
   * This is a method Javadoc comment.
   * Print the list of items.
   *
   * @param admin the admin.
   */
  protected void listMemberItems(Admin admin, Function<Item, Void> printItemFullInfo) {
    List<Member> members = admin.getMembers();
    for (Member m : members) {
      for (Item item : m.getItems()) {
        printItemFullInfo.apply(item);
      }
    }

  }

  /**
   * This is a method Javadoc comment.
   * Add the member to the ArrayList of Members
   */
  protected void hardcode(Admin admin, String displayMembersMessage) {
    Member john = new Member("John", "john@gmail", "0721234567", 2500, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item car = new Item("Volvo", 10, Category.VEHICLE, "Like new", john,
        new ArrayList<Contract>(), admin.getDay());
    john.addItem(car);
    Item ps = new Item("Play Station", 20, Category.TOY, "Used", john,
        new ArrayList<Contract>(), admin.getDay());
    john.addItem(ps);
    Item bicycle = new Item("Bicyle", 5, Category.SPORT, "New", john,
        new ArrayList<Contract>(), admin.getDay());
    john.addItem(bicycle);

    Member jane = new Member("Jane", "jane@gmail", "071123456", 3000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item motorcycle = new Item("Motorcycle", 10, Category.VEHICLE, "Like new", jane,
        new ArrayList<Contract>(), admin.getDay());
    jane.addItem(motorcycle);
    Item xbox = new Item("Xbox", 20, Category.TOY, "Used", jane, new ArrayList<Contract>(),
        admin.getDay());
    jane.addItem(xbox);
    Item tennis = new Item("Tennis", 5, Category.SPORT, "New", jane, new ArrayList<Contract>(),
        admin.getDay());
    jane.addItem(tennis);

    Member mark = new Member("Mark", "mark@gmail", "071123457", 5000, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item boat = new Item("Boat", 10, Category.VEHICLE, "Like new", mark,
        new ArrayList<Contract>(), admin.getDay());
    mark.addItem(boat);
    Item football = new Item("Football", 5, Category.SPORT, "New", mark,
        new ArrayList<Contract>(), admin.getDay());
    mark.addItem(football);

    Member bob = new Member("Bob", "bob@gmail", "073120057", 1000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item truck = new Item("Truck", 10, Category.VEHICLE, "Like new", bob,
        new ArrayList<Contract>(), admin.getDay());
    bob.addItem(truck);
    Item playstation = new Item("Playstation", 5, Category.TOY, "Used", bob,
        new ArrayList<Contract>(), admin.getDay());
    bob.addItem(playstation);
    Item basketball = new Item("Basketball", 7, Category.SPORT, "New", bob,
        new ArrayList<Contract>(), admin.getDay());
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

    print(displayMembersMessage);
    printMembers(admin.getMembers());
    admin.getMembers();
  }

  /**
   * This method to choose a category choice and returns the corresponding
   * Category enum value.
   *
   * @return the Category enum value corresponding to the user's choice
   */
  protected Category getCategoryInput() {
    try {
      String choice = getInput();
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
      throw new IllegalArgumentException();
    }
    return null;
  }


  private String getMessage(String key) {
    return messages.getString(key);
  }

}
