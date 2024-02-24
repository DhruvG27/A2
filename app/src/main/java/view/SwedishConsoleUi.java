package view;

import com.google.common.base.Utf8;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import model.Admin;
import model.Category;
import model.Contract;
import model.Item;
import model.Member;
import view.enums.MemberUserInput;

/**
 * The class for the console user interface.
 */
public class SwedishConsoleUi implements ConsoleView {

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
            print("Ogiltig inmatning, ange ett positivt tal!");
          }
        } else {
          print("Ogiltig inmatning, ange ett nummer!");
        }
      } catch (Exception e) {
        print("Ogiltig inmatning, ange ett nummer!");
      }
    }
  }

  public void printAddMember() {
    print("\nMedlemmarna:");
  }

  public void printError() {
    print("Inställande...");
  }

  private void printMember(Member m, String message) {
    print(m.getName() + ", " + m.getEmail() + ", "
        + m.getPhone() + message);
  }

  public void printMemberAdded(Member m) {
    printMember(m, " lagt till.");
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
    for (Member member : members) {
      print(member.getName() + ", " + member.getEmail() + ", Balans: "
          + member.getBalance() + ", Antal artiklar: " + member.getItems().size());
    }
    print("");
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
      print("Välj en medlem: ");
      for (int i = 0; i < members.size(); i++) {
        print("[" + (i + 1) + "] - " + members.get(i).getName());
      }
      print("[0] - Annullera");
      System.out.print("Ange ditt val:");
      String choice = getInput();
      try {
        int index = Integer.parseInt(choice) - 1;
        if (index == -1) {
          return null;
        } else if (index >= 0 && index < members.size()) {
          return members.get(index);
        } else {
          print("Ogiltigt val, försök igen!");
        }
      } catch (Exception e) {
        print("Ogiltig inmatning, ange ett nummer!");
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
          print(member.getName() + " har inga objekt listade");
          return null;
        } else {

          print("Välj ett objekt för medlemmen " + member.getName());

          for (int i = 0; i < member.getItems().size(); i++) {
            print("[" + (i + 1) + "] - " + member.getItems().get(i).getName());
          }

          print(MemberUserInput.CANCEL + " - Annullera");

          System.out.print("Ange ditt val: ");

          String choice = getInput();

          try {
            int index = Integer.parseInt(choice) - 1;
            if (index == -1) {
              return null;
            } else if (index >= 0 && index < member.getItems().size()) {
              return member.getItems().get(index);
            } else {
              print("Ogiltigt val, försök igen!");
            }
          } catch (Exception e) {
            print("Ogiltig inmatning, ange ett nummer!");
          }
        }

      } else {
        print("Ingen medlem har valts");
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
    print("\nLista medlemmar på ett utförligt sätt");
    for (Member m : members) {
      print(m.getName() + ", " + m.getEmail());
      if (!m.getItems().isEmpty()) {
        print("Föremål:");
        for (Item i : m.getItems()) {
          if (true) {
            print("- " + i.getName());
          }

        }
        printBorrowedItem(m);
        print("");
      } else {
        print("**Inget föremål ägt!**");
        print("");
      }

    }

  }

  private void printBorrowedItem(Member owner) {
    for (Contract c : owner.getContracts()) {
      Item borrowedItem = c.getItem();
      Member borrower = c.getBorrower();
      print("- " + borrowedItem.getName());
      print("  -- Lånad av " + borrower.getName());
      print("  -- Från " + c.getStart() + " till " + c.getEnd());
    }
  }

  /**
   * Print the Item full information.
   *
   * @param i the item
   */
  private void printItemFullInfo(Item i) {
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
  public List<Member> hardcode(Admin admin) {
    Member john = new Member("John", "john@gmail", "0721234567", 2500,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item car = new Item("Volvo", 10, Category.VEHICLE, "Som ny", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(car);
    Item ps = new Item("Play Station", 20, Category.TOY, "Begagnade", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(ps);
    Item bicycle = new Item("Bicyle", 5, Category.SPORT, "Ny", john, new ArrayList<Contract>(), admin.getDay());
    john.addItem(bicycle);

    Member jane = new Member("Jane", "jane@gmail", "071123456", 3000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item motorcycle = new Item("Motorcycle", 10, Category.VEHICLE,
        "Like new", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(motorcycle);
    Item xbox = new Item("Xbox", 20, Category.TOY, "Begagnade", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(xbox);
    Item tennis = new Item("Tennis", 5, Category.SPORT, "Ny", jane, new ArrayList<Contract>(), admin.getDay());
    jane.addItem(tennis);

    Member mark = new Member("Mark", "mark@gmail", "071123457", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item boat = new Item("Boat", 10, Category.VEHICLE, "Som ny", mark, new ArrayList<Contract>(), admin.getDay());
    mark.addItem(boat);
    Item football = new Item("Football", 5, Category.SPORT, "Ny", mark, new ArrayList<Contract>(), admin.getDay());
    mark.addItem(football);

    Member bob = new Member("Bob", "bob@gmail", "073120057", 1000,
        new ArrayList<Item>(), new ArrayList<Contract>(), admin.getDay(), admin.generateId());
    Item truck = new Item("Truck", 10, Category.VEHICLE, "Som ny", bob, new ArrayList<Contract>(), admin.getDay());
    bob.addItem(truck);
    Item playstation = new Item("Playstation", 5, Category.TOY, "Begagnade",
        bob, new ArrayList<Contract>(), admin.getDay());
    bob.addItem(playstation);
    Item basketball = new Item("Basketball", 7, Category.SPORT, "Ny", bob, new ArrayList<Contract>(), admin.getDay());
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

    printAddMember();
    printMemberAdded(john);
    printMemberAdded(bob);
    printMemberAdded(alice);
    printMemberAdded(mark);
    printMemberAdded(jane);

    return admin.getMembers();
  }

  /**
   * This method to choose a category choice and returns the corresponding
   * Category enum value.
   *
   * @return the Category enum value corresponding to the user's choice
   */
  private Category getCategoryInput() {
    while (true) {
      print("Välj en kategori:");
      print("1 - Verktyg");
      print("2 - Fordon");
      print("3 - Spel");
      print("4 - Leksak");
      print("5 - Sport");
      print("6 - Övrig");
      System.out.print("Ange ditt val: ");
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
        print("Ogiltig inmatning, ange ett nummer!");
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

  public Category getCategory() {
    print("Ange kategorin: ");
    return getCategoryInput();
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
}
