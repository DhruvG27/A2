package controller;

import java.util.ArrayList;
import java.util.List;
import model.Admin;
import model.Member;
import view.ConsoleUi;

/**
 * This is a class Javadoc comment.
 */
public class AdminController {

  /**
   * This is a method a javadoc comment.
   *
   * @param admin the admin
   * @param ui    the Console Ui
   */
  public void hardcode(Admin admin, ConsoleUi ui) {
    addMember(admin, ui);
  }

  /**
   * method to add member.
   *
   * @param admin as admin
   * @param ui as ui
   */
  public void addMember(Admin admin, ConsoleUi ui) {

    List<Member> members = ui.hardcode();
    ui.printAddMember();

    for (Member m : members) {
      Member addedMember = admin.addMember(m);
      ui.printMemberAdded(addedMember);
      
    }
  }

  /**
   * Adds a new member to the system.
   *
   * @param admin the admin
   * @param ui the Console Ui
   */
  public void addNewMember(Admin admin, ConsoleUi ui) {

    try {
      String name = ui.getName();
      String email = ui.getEmail();
      String phone = ui.getPhone();
      int balance = 0;

      Member member = new Member(name, email, phone, balance, new ArrayList<>(), 
                      new ArrayList<>(), admin.getDay(), admin.generateId());
      admin.addMember(member);
    } catch (Exception e) {
      ui.printInvalidChoice();
    }
  }


  /**
   * Updates the information of a member.
   *
   * @param admin  the admin
   * @param member the member to update
   * @param ui     the Console Ui
   */
  public void updateMemberInfo(Admin admin, Member member, ConsoleUi ui) {

    String name = ui.getName();
    String email = ui.getEmail();
    String phone = ui.getPhone();

    try {

      admin.updateMemberInformation(member, name, email, phone);

    } catch (Exception e) {
      ui.printInvalidChoice();
      updateMemberInfo(admin, member, ui);
    }

  }

  public void advanceDay(Admin admin, ConsoleUi ui) {
    admin.advanceTime();
  }
}
