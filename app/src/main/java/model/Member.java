package model;

import com.google.gson.annotations.Expose;
import java.util.ArrayList;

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
  private String username;
  private String password;
  private Role role;

  @Expose
  private ArrayList<Contract> contracts = new ArrayList<Contract>();
  @Expose
  private ArrayList<Item> items = new ArrayList<Item>();
  private ArrayList<String> ids = new ArrayList<String>();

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
                ArrayList<Item> items, ArrayList<Contract> contracts, Admin admin) {

    checkName(name);
    checkEmail(email);
    this.name = name;
    this.email = email;
    this.memberId = generateId();

    this.phone = phone;
    this.balance = balance;
    this.items = new ArrayList<>(items);
    this.contracts = new ArrayList<>(contracts);
    this.creation = admin != null ? admin.getDay() : 0;
  }

  /**
   * This is method javadoc comment.
   * It checks if the name is not empty, not less than 2 characters
   * and if the email is not empty, less than 2 characters and
   * of the correct format.
   *
   * @param name      the member's name
   * @param email     the member's email
   * @param phone     the member's phone
   * @param balance   the member's balance
   * @param items     the member's items
   * @param contracts the member's contracts
   */
  public Member(String name, String email, String phone, int balance,
                ArrayList<Item> items, ArrayList<Contract> contracts,
                Admin admin, String username, String password, Role role) {
    this(name, email, phone, balance, items, contracts, admin);
    this.role = role;
    this.username = username;
    this.password = password;
  }

  /**
   * Creates a new Member object with the same attributes as the given Member object.
   *
   * @param member the Member object to copy
   * @return a new Member object with the same attributes as the given Member object
   */

  public Member copy(Member member) {
    return member.clone();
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


  public void addCredits(int credits) {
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
   * Removes the specified item from the member's list of items.
   *
   * @param item  the item to be removed
   * @param admin the admin.
   */
  public void removeItem(Item item, Admin admin) {
    if (item.checkContracts(admin)) {
      throw new IllegalArgumentException("Item has contracts");
    }
    items.remove(item);
  }

  public void addContract(Contract contract) {
    contracts.add(contract);
  }

  public void removeContract(Contract contract) {
    contracts.remove(contract);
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

  public String getUsername() {
    return username;
  }

  public String getPassword() {
    return password;
  }

  public Role getRole() {
    return role;
  }


  //Move to controller

  /**
   * provide current balance.
   *
   * @param amount credit amount
   */
  public void deductBalance(int amount) {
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


  private String generateId() {
    StringBuffer buf = new StringBuffer();
    String chars = "abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    for (int i = 0; i < 6; i++) {
      int random = (int) (Math.random() * chars.length());
      buf.append(chars.substring(random, random + 1));
    }
    String id = buf.toString();
    if (ids.contains(id)) {
      return generateId();
    } else {
      ids.add(id);
      return id;
    }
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
  public void updateMemberInformation(String name, String email, String phone) {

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
