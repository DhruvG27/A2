package model;

import com.google.gson.annotations.Expose;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class Javadoc comment.
 * Responsible for adding a member to the club.
 */
public class Admin extends Member {

  @Expose
  private List<Member> members = new ArrayList<Member>();
  private int currentDay = 100;

  public Admin(String name, String email, String phone, int balance,
               ArrayList<Item> items, ArrayList<Contract> contracts,
               String username, String password) {
    super(name, email, phone, balance, items, contracts, null, username, password, Role.ADMIN);
  }

  /**
   * This is a method Javadoc comment.
   * It checks if the email and the phone number are unique
   * Add the member if they are
   *
   * @param name     the member's name
   * @param email    the member's email
   * @param memberId the member's Id
   * @param phone    the member's phone number
   * @param balance  the member's balance
   * @return the added member.
   */
  public Member addMember(String name, String email, String memberId, String phone,
                          int balance, ArrayList<Item> items, ArrayList<Contract> contracts, String username,
                          String password, Role role) {

    validate(email, phone);
    Member m = new Member(name, email, phone, balance, items, contracts, this, username, password, role);
    members.add(m);
    return m;
  }

  /**
   * Adds a member to the club using the provided Member object.
   *
   * @param m the Member object to add
   * @return the added member
   */
  public Member addMember(Member m) {
    return addMember(m.getName(), m.getEmail(), m.getMemberId(), m.getPhone(), m.getBalance(),
        m.getItems(), m.getContracts(), m.getUsername(), m.getPassword(), m.getRole());
  }


  /**
   * Checks if the email and phone number are unique.
   *
   * @param email the email to check
   * @param phone the phone number to check
   */
  private void validate(String email, String phone) {
    for (Member member : members) {
      if (member.getEmail().equals(email) || member.getPhone().equals(phone)) {
        throw new IllegalArgumentException("Email or phone already exists");
      }
    }
  }


  /**
   * Login with username and password.
   *
   * @param username the username
   * @param password the password to login
   */
  public Member login(String username, String password) {
    if (getUsername() != null && getPassword() != null
        && getUsername().equals(username) && getPassword().equals(password)) {
      return this;
    }

    for (Member member : members) {
      if (member.getUsername() != null && member.getPassword() != null
          && member.getUsername().equals(username) && member.getPassword().equals(password)) {
        return member;
      }
    }
    return null;
  }

  public void removeMember(Member member) {
    members.remove(member);
  }

  public int getDay() {
    return currentDay;
  }


  public List<Member> getMembers() {
    return Collections.unmodifiableList(members);
  }

  public void updateMemberInformation(Member member, String name, String email, String phone) {
    validate(email, phone);
    member.updateMemberInformation(name, email, phone);
  }

  public void advanceTime() {
    currentDay++;
  }
}
