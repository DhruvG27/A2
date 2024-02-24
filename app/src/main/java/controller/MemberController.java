package controller;

import model.Admin;
import model.Category;
import model.Item;
import model.Member;
import view.ConsoleUi;

/**
 * This is a class Javadoc comment.
 */
public class MemberController {

  /**
   * This is a method a javadoc comment.
   *
   * @param m  the member
   * @param ui the Console Ui
   */
  protected void addNewItem(Admin admin, Member m, ConsoleUi ui) {
    String name = ui.getName();
    int price = ui.getPrice();
    String description = ui.getDescription();
    Category category = ui.getCategory();
    try {
      m.addItem(name, price, description, category, admin.getDay());
    } catch (Exception e) {
      ui.print(e.getMessage());
    }

  }


  /**
   * This method updates the information of an item.
   *
   * @param member the member with item
   * @param item   the item to be updated
   * @param ui     the Console Ui
   */
  protected void updateItemInfo(Member member, Item item, ConsoleUi ui) {
    String name = ui.getName();
    int price = ui.getPrice();
    String description = ui.getDescription();

    try {
      member.updateItem(item, name, price, description);
    } catch (Exception e) {
      ui.printInvalidChoice();
    }
  }


  /**
   * This method removes an item from a member's list of items.
   *
   * @param selectItem the item to be removed
   * @param ui         the Console Ui
   */
  protected void removeItem(Admin admin, Member member, Item selectItem, ConsoleUi ui) {
    try {
      member.removeItem(selectItem, admin.getDay());
      ui.print(selectItem.getName());
    } catch (Exception e) {
      ui.print(e.getMessage());
    }
  }
}
