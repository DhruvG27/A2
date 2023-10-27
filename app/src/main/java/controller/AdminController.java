package controller;

import java.util.ArrayList;
import java.util.List;
import model.Admin;
import model.FileLoader;
import model.Member;
import view.ConsoleUi;

/**
 * This is a class Javadoc comment.
 */
public class AdminController {
  private final FileLoader fileLoader;

  public AdminController(FileLoader fileLoader) {
    this.fileLoader = fileLoader;
  }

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
   * @param ui    as ui
   */
  public void addMember(Admin admin, ConsoleUi ui) {
    Admin savedAdmin = fileLoader.fetch();
    List<Member> members = ui.hardcode(admin);
    if (savedAdmin != null) {
      members = savedAdmin.getMembers();
    }
    ui.printAddMember();

    for (Member m : members) {
      ui.printMemberAdded(m);

    }
  }

  /**
   * Adds a new member to the system.
   *
   * @param admin the admin
   * @param ui    the Console Ui
   */
  public void addNewMember(Admin admin, ConsoleUi ui) {

    try {
      String name = ui.getStringInput("Enter name: ");
      String email = ui.getStringInput("Enter email: ");
      String phone = ui.getStringInput("Enter phone: ");
      int balance = 0;

      Member member = new Member(name, email, phone, balance, new ArrayList<>(),
          new ArrayList<>(), admin);
      admin.addMember(member);
    } catch (Exception e) {
      ui.print("Invalid input, try again");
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

    String name = ui.getStringInput("Enter name: ");
    String email = ui.getStringInput("Enter email: ");
    String phone = ui.getStringInput("Enter phone: ");

    try {

      admin.updateMemberInformation(member, name, email, phone);

    } catch (Exception e) {
      ui.print("Invalid input, try again");
      updateMemberInfo(admin, member, ui);
    }

  }

  public void advanceDay(Admin admin, ConsoleUi ui) {
    admin.advanceTime();
  }
}
