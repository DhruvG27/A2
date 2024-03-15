package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class Javadoc comment.
 * Responsible for adding a member to the club.
 */
public class Admin {

  private final List<Member> members = new ArrayList<Member>();
  private final ArrayList<String> ids = new ArrayList<String>();
  private int currentDay = 100;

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
   */
  public void addMember(String name, String email, String memberId, String phone,
                        int balance, ArrayList<Item> items, ArrayList<Contract> contracts) {

    validate(email, phone);
    Member m = new Member(name, email, phone, balance, items, contracts, currentDay, memberId);
    members.add(m);
  }

  /**
   * Adds a member to the club using the provided Member object.
   *
   * @param m the Member object to add
   */
  public void addMember(Member m) {
    addMember(m.getName(), m.getEmail(), m.getMemberId(), m.getPhone(), m.getBalance(),
        m.getItems(), m.getContracts());
  }

  /**
   * Adds a member to the club using the provided Member object.
   *
   * @param name  the Member name
   * @param email the Member email
   * @param phone the Member phone
   */
  public void addMember(String name, String email, String phone) {
    addMember(name, email, generateId(), phone, 0, new ArrayList<>(), new ArrayList<>());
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

  /**
   * Generates a unique id for a member.
   *
   * @return the generated id
   */
  public String generateId() {
    StringBuffer buf = new StringBuffer();
    String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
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
}
