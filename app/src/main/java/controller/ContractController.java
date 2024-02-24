package controller;

import java.util.List;
import model.Admin;
import model.Contract;
import model.Item;
import model.Member;
import view.ConsoleView;

/**
 * The ContractController class handles the creation of new contracts
 * between members and items.
 */
public class ContractController {

  /**
   * Creates a new contract between a member and an item.
   *
   * @param admin the admin object containing all members and items
   * @param ui    the ConsoleUi object for user input and output
   */
  public void newContract(Admin admin, ConsoleView ui) {
    List<Member> members = admin.getMembers();
    try {
      ui.printSelectOwner();
      Member owner = ui.selectMember(members);
      if (owner == null) {
        return;
      }
      ui.printSelectBorrower();
      Member borrower = ui.selectMember(members);
      if (borrower == null) {
        return;
      }
      ui.printCurrentDay(admin);
      ui.printStart();
      int start = ui.getIntInput();
      ui.printEnd();
      int end = ui.getIntInput();
      Item item = ui.selectItem(owner);
      if (item == null) {
        return;
      }
      // checkrange returns true if available
      if (item.checkRange(start, end)) {
        Contract contract = new Contract(start, end, owner, borrower, item, admin.getDay());
        owner.addContract(contract);
        item.addContract(contract);

        ui.contractCreated();

      } else {
        ui.itemNotAvailable(item.getName());
      }
    } catch (Exception e) {
      ui.print(e.getMessage());
    }
  }
}
