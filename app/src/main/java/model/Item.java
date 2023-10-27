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
  private Boolean available;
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

  // no quantity, take it out
  public Item(String name, int price, Category category, String description,
              Boolean available, Member owner, List<Contract> contracts, Admin admin) {
    this.name = name;
    this.price = price;
    this.category = category;
    this.description = description;
    this.available = available;
    this.creation = admin.getDay();
    this.owner = owner.clone();
    this.contracts = new ArrayList<>(contracts);
  }

  /**
   * Creates a copy of the given item.
   *
   * @param item the item to copy
   * @return a new item with the same properties as the given item
   */
  public Item copy(Item item) {
    return item.clone();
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


  public Boolean getAvailable() {
    return available;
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
   * update availability of item.
   *
   * @param available the availability.
   * @param admin     the admin.
   */
  public void updateAvailability(Boolean available, Admin admin) {
    for (Contract contract : contracts) {
      if (admin.getDay() < contract.getStart() || admin.getDay() > contract.getEnd()) {
        this.available = true;
      } else {
        this.available = false;
      }
    }
  }

  /**
   * check if item has contracts.
   *
   * @param admin the admin.
   * @return true if item has contracts.
   */
  public Boolean checkContracts(Admin admin) {
    for (Contract contract : contracts) {
      if (admin.getDay() < contract.getStart()) {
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
    this.available = available2;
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
}
