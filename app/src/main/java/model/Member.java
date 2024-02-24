package model;

import java.util.ArrayList;
import java.util.List;

/**
 * This is a class Javadoc comment.
 */
public class Member implements Cloneable {

  private String name;
  private String email;
  private String memberId;
  private String phone;
  private int balance;
  private int creation;
  private ArrayList<Contract> contracts = new ArrayList<Contract>();
  private ArrayList<Item> items = new ArrayList<Item>();

  /**
   * This is method javadoc comment.
   * It checks if the name is not empty, not less than 2 characters
   * and if the email is not empty, less than 2 characters and
   * of the correct format.
   *
   * @param name    the member's name
   * @param email   the member's email
   * @param phone   the member's phone
   * @param balance the member's balance
   * @param items   the member's items
   */
  public Member(String name, String email, String phone, int balance,
                ArrayList<Item> items, ArrayList<Contract> contracts, int currentDay, String memberId) {

    checkName(name);
    checkEmail(email);
    this.name = name;
    this.email = email;
    this.memberId = memberId;

    this.phone = phone;
    this.balance = balance;
    this.items = new ArrayList<>(items);
    this.contracts = new ArrayList<>(contracts);
    this.creation = currentDay;
  }


  private void checkName(String name) {
    if ("".equals(name) || name.length() < 2) {
      throw new IllegalArgumentException("Name can not be empty or less than 2 characters");
    }
  }

  private void checkEmail(String email) {
    var parts = email.split("@");
    if (email.length() < 3 || !email.contains("@") || parts.length != 2
        || parts[0].length() < 1 || parts[1].length() < 1) {
      throw new IllegalArgumentException("Email must be at least 3"
          + " characters and contain @ in the format x@y");
    }
  }


  protected void addCredits(int credits) {
    balance += credits;
  }

  /**
   * Adds the specified item to the member's list of items.
   * If the item's owner is the member, adds 200 credits to the member's balance.
   *
   * @param item the item to be added
   */
  public void addItem(Item item) {
    items.add(item);
    this.balance += 100;
  }

  /**
   * Adds the specified item to the member's list of items.
   * If the item's owner is the member, adds 200 credits to the member's balance.
   */
  public void addItem(String name, int price, String description, Category category, int day) {
    List<Contract> contracts = new ArrayList<>();
    boolean hasItemWithSameName = getItems().stream().map(Item::getName).anyMatch(name::equals);
    if (hasItemWithSameName) {
      throw new IllegalArgumentException("Item with name " + name + " already exists for member " + getName());
    } else {
      Item item = new Item(name, price, category, description, this, contracts, day);
      addItem(item);
    }
  }

  /**
   * update availability of item.
   *
   * @param name        for name
   * @param price       for price
   * @param description for description
   */
  public void updateItem(Item item, String name, int price, String description) {
    item.updateItem(name, price, description, new ArrayList<>());
  }

  /**
   * Removes the specified item from the member's list of items.
   *
   * @param item       the item to be removed.
   * @param currentDay the current day.
   */
  public void removeItem(Item item, int currentDay) {
    if (item.checkContracts(currentDay)) {
      throw new IllegalArgumentException("Item has contracts");
    }
    items.remove(item);
  }

  public void addContract(Contract contract) {
    contracts.add(contract);
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public String getMemberId() {
    return memberId;
  }

  public String getPhone() {
    return phone;
  }

  public int getBalance() {
    return balance;
  }

  /**
   * provide current balance.
   *
   * @param amount credit amount
   */
  protected void deductBalance(int amount) {
    if (balance >= amount) {
      balance -= amount;
    } else {
      throw new IllegalArgumentException("Not enough credits or Insufficient credits");
    }
  }

  public int getCreation() {
    return creation;
  }

  public ArrayList<Contract> getContracts() {
    return new ArrayList<>(contracts);
  }

  public ArrayList<Item> getItems() {
    return new ArrayList<>(items);
  }


  /**
   * Updates the member's name, email, and phone number.
   * Throws an IllegalArgumentException if the name or email is invalid.
   *
   * @param name  the new name of the member
   * @param email the new email of the member
   * @param phone the new phone number of the member
   * @throws IllegalArgumentException if the name or email is invalid
   */
  protected void updateMemberInformation(String name, String email, String phone) {
    checkName(name);
    checkEmail(email);

    this.name = name;
    this.email = email;
    this.phone = phone;

    for (Item item : items) {
      item.updateOwner(this);
    }
  }

  @Override
  public Member clone() {
    try {
      Member clone = (Member) super.clone();
      clone.items = new ArrayList<>(this.items);
      clone.contracts = new ArrayList<>(this.contracts);
      return clone;
    } catch (CloneNotSupportedException e) {
      throw new AssertionError(); // should not happen
    }
  }
}
