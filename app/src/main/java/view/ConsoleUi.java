package view;

import java.util.List;
import model.Admin;
import model.Category;
import model.Item;
import model.Member;

/**
 * Encapsulates the generic view functionality.
 * The view has a  language english, which can be overriden with specific languages
 */
public interface ConsoleUi {

  /**
   * This is a method Javadoc comment.
   * Get the choice from the user.
   *
   * @return the choice.
   */
  int getIntInput();

  void printError();

  /**
   * This is a method javadoc comment
   * it prints a member full information.
   */
  void printMemberFullInfo(Member m);

  /**
   * Print all the members in a simple way.
   *
   * @param members the list of members.
   */
  void simpleListMember(List<Member> members);

  /**
   * This is a method Javadoc comment.
   * Select a member from the list.
   *
   * @param members the list of members.
   * @return the selected member.
   */
  Member selectMember(List<Member> members);

  /**
   * method for selecting item when member has already been selected.
   *
   * @param member the member
   * @return the selected item
   */
  Item selectItem(Member member);

  /**
   * This is a method Javadoc comment.
   * Lists the member's detail in a verbose way.
   *
   * @param members the member who are being listed
   */
  void verboseListMember(Iterable<Member> members);


  /**
   * This is a method Javadoc comment.
   * Print the list of items.
   *
   * @param admin the admin.
   */
  void listMemberItems(Admin admin);

  /**
   * This is a method Javadoc comment.
   * Add the member to the ArrayList of Members
   */
  void hardcode(Admin admin);


  /**
   * Print the current day.
   *
   * @param admin the admin.
   */
  void printCurrentDay(Admin admin);

  void printExiting();

  void printInvalidChoice();

  void printBackToPrevMenu();

  String getPhone();

  String getEmail();

  String getName();

  int getPrice();

  String getDescription();

  Category getCategory();

  void printStart();

  void printEnd();

  void contractCreated();

  void itemNotAvailable(String name);

  void printSelectOwner();

  void printSelectBorrower();

  void print(String message);
}
