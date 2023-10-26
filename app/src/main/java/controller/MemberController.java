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

    String name = ui.getStringInput("Enter item name: ");
    int price = ui.getIntInput("Enter item price: ");
    String description = ui.getStringInput("Enter item description: ");
    Category category = ui.getCategoryInput("Enter item category: ");
    Boolean available = true;
    List<Contract> contracts = new ArrayList<>();

    Item item = new Item(name, price, category, description, available, m, contracts, admin);
    m.addItem(item);
  }


  /**
   * This method updates the information of an item.
   *
   * @param item the item to be updated
   * @param ui the Console Ui
   */
  public void updateItemInfo(Item item, ConsoleUi ui) {

    String name = ui.getStringInput("Enter item's new name: ");
    int price = ui.getIntInput("Enter item's new price: ");
    String description = ui.getStringInput("Enter item's new description: ");
    Boolean available = true;
    List<Contract> contracts = new ArrayList<>();

    try {
      item.updateItem(name, price, description, available, contracts);
    } catch (Exception e) {
      ui.print("Invalid input, try again");
    }
  }


  /**
   * This method removes an item from a member's list of items.
   *
   * @param selectItem the item to be removed
   * @param ui the Console Ui
   */
  public void removeItem(Admin admin, Member member, Item selectItem, ConsoleUi ui) {
    try {
      member.removeItem(selectItem, admin);
      ui.print(selectItem.getName() + " has been removed");
    } catch (Exception e) {
      ui.print("Item on contract can't be deleted");
    }
  }
}
