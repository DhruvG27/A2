package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SLSTesting {

  @Test
  // Check that there are at least 3 members in the system
  public void testMemberListSizeGreaterThanTwo() {
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");
    Member m1 = new Member("M1", "M1@gmail", "3452345135", 500, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 100, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);
    Member m3 = new Member("M3", "M3@gmail", "3452351345", 100, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);

    admin.addMember(m1);
    admin.addMember(m2);
    admin.addMember(m3);

    assertTrue(admin.getMembers().size() > 2, "Member list size should be greater than 2");
  }

  @Test
  // Check that one member (M1) with 500 credits. M1 has two items for lending, I1
  // with cost 50 one cheap I2 cost 10
  public void memberData() {
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");

    Member m1 = new Member("M1", "M1@gmail", "3452345135", 500, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);
    assertEquals(500, m1.getBalance(), "M1 should have 500 credits");
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 100, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);
    Member m3 = new Member("M3", "M3@gmail", "3452351345", 100, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);

    admin.addMember(m1);
    admin.addMember(m2);
    admin.addMember(m3);

    Item i1 = new Item("I1", 50, Category.OTHER, "null", true, m1, new ArrayList<Contract>(), admin);
    Item i2 = new Item("I2", 10, Category.OTHER, "null", true, m1, new ArrayList<Contract>(), admin);


    m1.addItem(i1);
    m1.addItem(i2);

    Contract contractM3 = new Contract(5, 7, m3, m1, i2, i2.getPrice());
    m3.addContract(contractM3);

    assertEquals(3, admin.getMembers().size(), "Member list size should be 3");
    assertEquals(2, m1.getItems().size(), "M1 should have 2 items");
    assertEquals(50, i1.getPrice(), "I1 should have price 50");
    assertEquals(10, i2.getPrice(), "I2 should have price 10");
    assertEquals(100, m2.getBalance(), "M2 should have 100 credits");
    assertEquals(0, m2.getItems().size(), "M2 should have 0 items");
    assertEquals(5, contractM3.getStart(), "M3 should have a contract that starts on day 5");
    assertEquals(7, contractM3.getEnd(), "M3 should have a contract that ends on day 7");
  }

  @Test
  // check that create member works with duplicate email and phone
  public void checkCreateMember() {

    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");

    // Create a member with name: "Allan Turing", email: "allan@enigma.com", phone:
    // "123456"
    Member allan = new Member("Allan Turing", "allan@enigma.com", "123456", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);
    admin.addMember(allan);
    assertEquals("Allan Turing", allan.getName(), "Name should be Allan Turing");
    assertEquals("allan@enigma.com", allan.getEmail(), "Email should be allan@enigma.com");
    assertEquals("123456", allan.getPhone(), "Phone should be 123456");
    assertEquals(0, allan.getBalance(), "Balance should be 0");
    assertEquals(0, allan.getItems().size(), "Items should be empty");
    assertEquals(0, allan.getContracts().size(), "Contracts should be empty");
    assertTrue(allan.getMemberId().length() == 6, "Member ID should be 6 characters long");

    // Create a member with name: "Turing", email: "allan@enigma.com", phone: "123".
    // Check that the member is not created (duplicate email)
    Member turing = new Member("Turing", "allan@enigma.com", "123", 0, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);
    assertThrows(IllegalArgumentException.class, () -> {
      admin.addMember(turing);
    });

    // Create a membner with name: "Turing", email: "turing@enigma.com", phone:
    // "123456". Check that the member is not created (duplicate phone)
    Member turing2 = new Member("Turing", "turing@enigma.com", "123456", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);
    assertThrows(IllegalArgumentException.class, () -> {
      admin.addMember(turing2);
    });

    Member turing3 = new Member("Turing", "turing@enigma.com", "123", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);
    admin.addMember(turing3);
    assertEquals("Turing", turing3.getName(), "Name should be Turing");
    assertEquals("turing@enigma.com", turing3.getEmail(), "Email should be allan@enigma.com");
    assertEquals("123", turing3.getPhone(), "Phone should be 123456");
    assertEquals(0, turing3.getBalance(), "Balance should be 0");
    assertEquals(0, turing3.getItems().size(), "Items should be empty");
    assertEquals(0, turing3.getContracts().size(), "Contracts should be empty");
    assertTrue(turing3.getMemberId().length() == 6, "Member ID should be 6 characters long");
  }

  /*
  @Test
  public void testDeleteMember() {

    Admin admin = new Admin();

    // Create a member with name: "Allan Turing", email: "allan@enigma", phone:
    // "123456"
    Member allan = new Member("Allan Turing", "allan@enigma", "123456", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);
    admin.addMember(allan);
    Member allanCopy = allan;
    assertEquals(1, admin.getMembers().size(), "Member list size should be 1");

    // Delete the member
    admin.removeMember(allanCopy);
    assertEquals(0, admin.getMembers().size(), "Member list size should be 0");
  } */

  @Test
  public void testCreateItem() {
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");

    // Create a member with name: "Allan Turing", email: "allan@enigma", phone:
    // "123456"
    Member allan = new Member("Allan Turing", "allan@enigma", "123456", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);
    admin.addMember(allan);

    // Create an item with name: "Item1", price: 100, category: OTHER, description:
    // "null", available: true, availableDays: 0, owner: allan
    Item item1 = new Item("Item1", 100, Category.OTHER, "null", true, allan, new ArrayList<Contract>(), admin);
    allan.addItem(item1);
    assertTrue(allan.getBalance() == 100, "Allan's credits should have been 100.");
    assertEquals(1, allan.getItems().size(), "Item list size should be 1");
    assertEquals(allan.getItems().get(0), item1, "Item1 should be at the first index.");
    assertEquals("Item1", item1.getName(), "Item name should be Item1");
    assertEquals(100, item1.getPrice(), "Item price should be 100");
    assertEquals(Category.OTHER, item1.getCategory(), "Item category should be OTHER");
    assertEquals("null", item1.getDescription(), "Item description should be null");
    assertTrue(item1.getAvailable(), "Item availability should be true");
    assertEquals("Allan Turing", item1.getOwner().getName(), "Item owner should be allan");
    assertEquals(0, item1.getContracts().size(), "Item contracts should be empty");

  }

  /*
   * 2.2 Delete item
   * Select a member with one or several items
   * Delete one of the member's items that is not involved in any contract
   * Check that the item was deleted from the members owned items
   */

  @Test
  public void testDeleteItem() {
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");

    // Create a member with name: "Allan Turing", email: "allan@enigma", phone:
    // "123456"
    Member allan = new Member("Allan Turing", "allan@enigma", "123456", 0, new ArrayList<Item>(),
        new ArrayList<Contract>(), admin);

    Member turing = new Member("Turing", "turing@enigma", "342523", 0, new ArrayList<Item>(), new ArrayList<Contract>(),
        admin);


    // Create an item with name: "Item1", price: 100, category: OTHER, description:
    // "null", available: true, availableDays: 0, owner: allan
    Item item1 = new Item("Item1", 100, Category.OTHER, "null", true, allan, new ArrayList<Contract>(), admin);
    allan.addItem(item1);
    Item item2 = new Item("Item2", 100, Category.OTHER, "null", true, allan, new ArrayList<Contract>(), admin);
    allan.addItem(item2);

    Contract contract = new Contract(99, 110, allan, turing, item2, 0);
    item2.addContract(contract);

    admin.addMember(turing);
    admin.addMember(allan);

    assertEquals(200, allan.getBalance(), "Allan's credits should have been 200. (2 items added)");
    assertEquals(2, allan.getItems().size(), "Item list size should be 1");
    assertEquals(allan.getItems().get(0), item1, "Item1 should be at the first index.");
    assertEquals("Item1", item1.getName(), "Item name should be Item1");
    assertEquals(100, item1.getPrice(), "Item price should be 100");
    assertEquals(Category.OTHER, item1.getCategory(), "Item category should be OTHER");
    assertEquals("null", item1.getDescription(), "Item description should be null");
    assertTrue(item1.getAvailable(), "Item availability should be true");

    assertEquals("Allan Turing", item1.getOwner().getName(), "Item owner should be Allan Turing");
    assertFalse(item1.getOwner().getName() == "Turing", "Secondary test");
    assertEquals(contract, item2.getContracts().get(0), "Item contracts should be one");

    // Delete the item
    allan.removeItem(item1, admin);
    assertEquals(1, allan.getItems().size(), "Item list size should be 1");
    assertEquals("Item2", allan.getItems().get(0).getName(), "Item2 should be at the first index.");

    assertFalse(allan.getItems().contains(item1), "Item1 should have been returned for allan");
  }


  @Test
  public void testCanEstablishContract() {
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");
    Member m1 = new Member("M1", "M1@gmail", "3452345135", 500, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m1);
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 100, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m2);
    Item i2 = new Item("I2", 10, Category.OTHER, "null", true, m1, new ArrayList<Contract>(), admin);
    m1.addItem(i2);
    Contract contractM1 = new Contract(101, 103, m1, m2, i2, i2.getPrice());
    i2.addContract(contractM1);

    assertTrue(i2.getContracts().contains(contractM1), "The contract should show up in the contract list");

  }


  /*
   * not possinle to finish the unit testing on contracts because the validation and checks are not all in the models.
   */

  /*
  @Test
  public void testCannotEstablishContractInsufficientBalance() {
    Admin admin = new Admin();
    Member m1 = new Member("M1", "M1@gmail", "3452345135", 0, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m1);
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 0, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m2);
    Item i1 = new Item("I1", 1000000, Category.OTHER, "null", true, m1, new ArrayList<Contract>(), admin);
    m1.addItem(i1);
    Contract contractM2 = new Contract(101, 103, m1, m2, i1, i1.getPrice());

    assertFalse(i1.getContracts().contains(contractM2), "The contract should not show up in the contract list");
  }

  @Test
  public void testCannotEstablishContractItemNotAvailable() {
    Admin admin = new Admin();
    Member m1 = new Member("M1", "M1@gmail", "3452345135", 500, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m1);
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 100, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m2);
    Item i1 = new Item("I1", 50, Category.OTHER, "null", false, m1, new ArrayList<Contract>(), admin);
    m1.addItem(i1);
    Contract contractM2 = new Contract(101, 103, m1, m2, i1, i1.getPrice());
    //assertFalse(contractM2.canEstablishContract());
  }

  @Test
  public void testCannotEstablishContractTimeConflict1() {
    Admin admin = new Admin();
    Member m1 = new Member("M1", "M1@gmail", "3452345135", 500, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m1);
    Member m2 = new Member("M2", "M2@gmail", "3452341345", 100, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m2);
    Member m3 = new Member("M3", "M3@gmail", "3452321341", 100, new ArrayList<Item>(), new ArrayList<Contract>(), admin);
    admin.addMember(m3);
  
    Item i2 = new Item("I2", 10, Category.OTHER, "null", true, m1, new ArrayList<Contract>(), admin);
    m1.addItem(i2);
    Contract contractM2 = new Contract(104, 106, m1, m2, i2, i2.getPrice());
    m2.addContract(contractM2);

    // Create a contract with the same start and end dates for the same item
    Contract contractM3 = new Contract(104, 106, m1, m3, i2, i2.getPrice());  
    //assertFalse(contractM3.canEstablishContract());
  } */


}
