package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Item class.
 */
public class Item implements Cloneable {

  private String name;
  private int price;
  private Category category;
  private String description;
  private int creation;
  private Member owner;
  private List<Contract> contracts = new ArrayList<>();

  /**
   * The item constructor.
   *
   * @param name        the item's name
   * @param price       the item's price
   * @param category    the item's category
   * @param description the item's description
   * @param owner       the owner of the item.
   */

  public Item(String name, int price, Category category, String description, Member owner, List<Contract> contracts,
      int currentDay) {
    this.name = name;
    this.price = price;
    this.category = category;
    this.description = description;
    this.creation = currentDay;
    this.owner = owner.clone();
    this.contracts = new ArrayList<>(contracts);
  }


  public String getName() {
    return name;
  }

  public int getPrice() {
    return price;
  }

  public Category getCategory() {
    return category;
  }

  public String getDescription() {
    return description;
  }

  public int getCreation() {
    return creation;
  }

  public Member getOwner() {
    return owner.clone();
  }

  public ArrayList<Contract> getContracts() {
    return new ArrayList<>(contracts);
  }

  public void addContract(Contract contract) {
    contracts.add(contract);
  }

  /**
   * check if item has contracts.
   *
   * @param currentDay the current day.
   * @return true if item has contracts.
   */
  public Boolean checkContracts(int currentDay) {
    for (Contract contract : contracts) {
      if (currentDay < contract.getStart()) {
        return true;
      }
    }
    return false;
  }

  /**
   * update availability of item.
   *
   * @param name2        for name
   * @param price2       for price
   * @param description2 for description
   * @param available2   for availability
   * @param contracts2   for contracts
   */
  public void updateItem(String name2, int price2, String description2, Boolean available2,
      List<Contract> contracts2) {
    this.name = name2;
    this.price = price2;
    this.description = description2;
    this.contracts = Collections.unmodifiableList(contracts2);

  }

  @Override
  public Item clone() {
    Item clone;
    try {
      clone = (Item) super.clone();
      clone.contracts = new ArrayList<>(this.contracts);
      return clone;
    } catch (CloneNotSupportedException e) {
      throw new AssertionError(); // should not happen
    }

  }

  public void updateOwner(Member owner) {
    this.owner = owner.clone();
  }

  /**
   * check if item is available for the date range.
   *
   * @param start the start date.
   * @param end   the end date.
   * @return true if item is available.
   */
  public boolean checkRange(int start, int end) {

    boolean ret = false;

    if (contracts.isEmpty()) {
      return true;
    } else {
      for (Contract contract : this.contracts) {
        if (start < contract.getStart() && end < contract.getStart() || start > contract.getEnd()
            && end > contract.getEnd()) {
          ret = true;
        } else {
          ret = false;
          break;
        }
      }
      return ret;
    }
  }
}
