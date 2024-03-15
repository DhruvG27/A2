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

/**
 * The class for the console user interface.
 */
public class SwedishConsoleUi extends AbstractConsoleUi implements ConsoleUi {

  public SwedishConsoleUi() {
    super(Language.SWEDISH);
  }

  /**
   * This is a method javadoc comment
   * it prints a member full information.
   */
  public void printMemberFullInfo(Member m) {
    if (m != null) {
      print(m.getName() + ", " + m.getEmail() + ", " + m.getMemberId() + ", Telefon: "
          + m.getPhone() + ", Balans: " + m.getBalance() + ", skapas: " + m.getCreation());
    }
  }

  /**
   * Print all the members in a simple way.
   *
   * @param members the list of members.
   */
  public void simpleListMember(List<Member> members) {
    print("\nLista medlemmar på ett enkelt sätt:");
    List<Member> sortedMembers = new ArrayList<Member>(members);
    sortedMembers.sort((m1, m2) -> m1.getMemberId().compareTo(m2.getMemberId()));
    for (Member member : sortedMembers) {
      print(member.getName() + ", " + member.getEmail() + ", Balans: "
          + member.getBalance() + ", Antal artiklar: " + member.getItems().size());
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
    print("\nLista medlemmar på ett utförligt sätt");
    verboseListMember(members, printBorrowedItem, "Föremål", "**Inget föremål ägt!**");
  }

  private final Function<Member, Void> printBorrowedItem = (Member owner) -> {
    for (Contract c : owner.getContracts()) {
      Item borrowedItem = c.getItem();
      Member borrower = c.getBorrower();
      print("- " + borrowedItem.getName());
      print("  -- Lånad av " + borrower.getName());
      print("  -- Från " + c.getStart() + " till " + c.getEnd());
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
   * @param i the item
   */
  private final Function<Item, Void> printItemFullInfo = (Item i) -> {
    print("");
    print("Namn:" + i.getName());
    print("Utlåningskostnad: " + i.getPrice());
    print("Skapad: " + i.getCreation());
    print("Kategori: " + i.getCategory());
    print("kort beskrivning: " + i.getDescription());
    print("Ägare: " + i.getOwner().getName());
    print("Kontrakt: ");
    for (Contract c : i.getContracts()) {
      print(" -lånas ut till: " + c.getBorrower().getName());
      print(" -Från: " + c.getStart() + " till " + c.getEnd());
    }
    return null;
  };

  /**
   * This is a method Javadoc comment.
   * Add the member to the ArrayList of Members
   */
  public void hardcode(Admin admin) {
    hardcode(admin, "\nMedlemmarna:");
  }

  /**
   * Print the current day.
   *
   * @param admin the admin.
   */
  public void printCurrentDay(Admin admin) {
    print("** Nuvarande dag: " + admin.getDay() + " **");
  }

  public void printExiting() {
    System.out.println("Avslutar...");
  }

  public void printInvalidChoice() {
    System.out.println("Ogiltigt val");
  }

  public void printBackToPrevMenu() {
    System.out.println("Går tillbaka till föregående meny...");
  }

  public String getPhone() {
    print("Ange telefonnumret: ");
    return getInput();
  }

  public String getEmail() {
    print("Ange e-postadressen: ");
    return getInput();
  }

  public String getName() {
    print("Ange namnet:");
    return getInput();
  }

  public int getPrice() {
    print("Ange priset: ");
    return getIntInput();
  }

  public String getDescription() {
    print("Ange beskrivningen: ");
    return getInput();
  }

  /**
   * Choose category.
   *
   * @return category chosen
   */
  public Category getCategory() {
    print("Ange kategorin: ");
    while (true) {
      print("Välj en kategori:");
      print("1 - Verktyg");
      print("2 - Fordon");
      print("3 - Spel");
      print("4 - Leksak");
      print("5 - Sport");
      print("6 - Övrig");
      System.out.print("Ange ditt val: ");
      try {
        getCategoryInput();
      } catch (IllegalArgumentException e) {
        print("Ogiltig inmatning, ange ett nummer!");
        return null;
      }
    }
  }

  public void printStart() {
    print("Ange startdatum: ");
  }

  public void printEnd() {
    print("Ange slutdatum: ");
  }

  public void contractCreated() {
    print("Kontrakt skapat!");
    print("");
  }

  public void itemNotAvailable(String name) {
    print("Objektet är inte tillgängligt.");
  }

  public void printSelectOwner() {
    print("Välj objektets ägare: ");
  }


  public void printSelectBorrower() {
    print("Välj objektets låntagare: ");
  }

  @Override
  public void print(String message) {
    super.print(message);
  }
}
