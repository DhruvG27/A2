package controller;

import java.util.ArrayList;
import java.util.List;
import model.Admin;
import model.Category;
import model.Contract;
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
  public void addNewItem(Admin admin, Member m, ConsoleUi ui) {
    String name = ui.getName();
    int price = ui.getPrice();
    String description = ui.getDescription();
    Category category = ui.getCategory();
    List<Contract> contracts = new ArrayList<>();

    boolean hasItemWithSameName = m.getItems().stream().map(Item::getName).anyMatch(name::equals);
    if (hasItemWithSameName) {
      System.out.print("Item with name " + name + " already exists for member " + m.getName());
    } else {
      Item item = new Item(name, price, category, description, m, contracts, admin.getDay());
      m.addItem(item);
    }
  }


  /**
   * This method updates the information of an item.
   *
   * @param item the item to be updated
   * @param ui   the Console Ui
   */
  public void updateItemInfo(Item item, ConsoleUi ui) {

    String name = ui.getName();
    int price = ui.getPrice();
    String description = ui.getDescription();
    Boolean available = true;
    List<Contract> contracts = new ArrayList<>();

    try {
      item.updateItem(name, price, description, available, contracts);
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
  public void removeItem(Admin admin, Member member, Item selectItem, ConsoleUi ui) {
    try {
      member.removeItem(selectItem, admin.getDay());
      ui.print(selectItem.getName());
    } catch (Exception e) {
      ui.print(e.getMessage());
    }
  }
}
