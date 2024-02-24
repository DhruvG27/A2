package view;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import model.Admin;
import model.Category;
import model.Contract;
import model.Item;
import model.Member;
import view.enums.Language;
import view.enums.MemberUserInput;

/**
 * The class for the console user interface.
 */
public class EnglishConsoleUi extends AbstractConsoleUi implements ConsoleUi {

  public EnglishConsoleUi() {
    super(Language.ENGLISH);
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
    List<Member> sortedMembers = new ArrayList<Member>(members);
    sortedMembers.sort((m1, m2) -> m1.getName().compareTo(m2.getName()));
    for (Member member : sortedMembers) {
      print(member.getName() + ", " + member.getEmail() + ", Balance: "
          + member.getBalance() + ", Number of Items: " + member.getItems().size());
    }
    print("");
  }

  /**
   * This is a method Javadoc comment.
   * Lists the member's detail in a verbose way.
   *
   * @param members the member who are being listed
   */
  public void verboseListMember(Iterable<Member> members) {
    print("\nList members in a verbose way");
    verboseListMember(members, printBorrowedItem, "Items", "**No item owned!**");
  }

  private final Function<Member, Void> printBorrowedItem = (Member owner) -> {
    for (Contract c : owner.getContracts()) {
      Item borrowedItem = c.getItem();
      Member borrower = c.getBorrower();
      print("- " + borrowedItem.getName());
      print("  -- Borrowed by " + borrower.getName());
      print("  -- From " + c.getStart() + " to " + c.getEnd());
    }
    return null;
  };

  /**
   * This is a method Javadoc comment.
   * Print the list of items.
   *
   * @param admin the admin.
   */
  public void listMemberItems(Admin admin) {
    listMemberItems(admin, printItemFullInfo);
  }

  /**
   * Print the Item full information.
   *
   * @param item the item
   */
  private final Function<Item, Void> printItemFullInfo = (Item item) -> {
    print("");
    print("Name:" + item.getName());
    print("Lending cost: " + item.getPrice());
    print("Created: " + item.getCreation());
    print("Category: " + item.getCategory());
    print("Short Description: " + item.getDescription());
    print("Owner: " + item.getOwner().getName());
    print("Contracts: ");
    for (Contract c : item.getContracts()) {
      print(" -lent to: " + c.getBorrower().getName());
      print(" -From: " + c.getStart() + " to " + c.getEnd());
    }
    return null;
  };

  /**
   * This is a method Javadoc comment.
   * Add the member to the ArrayList of Members
   */
  public void hardcode(Admin admin) {
    hardcode(admin, "\nThe Members:");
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

  /**
   * Choose category.
   *
   * @return category chosen
   */
  public Category getCategory() {
    print("Enter the category: ");
    while (true) {
      print("Choose a category:");
      print("1 - Tool");
      print("2 - Vehicle");
      print("3 - Game");
      print("4 - Toy");
      print("5 - Sport");
      print("6 - Other");
      System.out.print("Enter your choice: ");
      try {
        return getCategoryInput();
      } catch (IllegalArgumentException e) {
        print("Invalid input, enter a number!");
        return null;
      }
    }
  }

  public void printStart() {
    print("Enter the start date: ");
  }

  public void printEnd() {
    print("Enter the end date: ");
  }

  public void contractCreated() {
    print("Contract created!");
    print("");
  }

  public void itemNotAvailable(String name) {
    print("Item is not available.");
  }

  public void printSelectOwner() {
    print("Select the owner of the item: ");
  }

  public void printSelectBorrower() {
    print("Select the borrower of the item: ");
  }

  @Override
  public void print(String message) {
    super.print(message);
  }
}
