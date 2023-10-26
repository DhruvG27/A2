package controller;


import java.util.List;
import model.Admin;
import model.Contract;
import model.Item;
import model.Member;
import view.ConsoleUi;


/**
 * The ContractController class handles the creation of new contracts 
 * between members and items.
 */
public class ContractController {

  /**
   * Creates a new contract between a member and an item.
   *
   * @param admin the admin object containing all members and items
   * @param ui the ConsoleUi object for user input and output
   */
  public void newContract(Admin admin, ConsoleUi ui) {
    List<Member> members = admin.getMembers();
    try {
      Member owner = ui.selectMember(members, "Select the member to lend an item.");
      Item item = ui.selectItem(owner, "Select the member and item to be borrowed.");

      Boolean available = item.getAvailable();

      if (owner.getItems().isEmpty()) {
        ui.print(owner.getName() + " has no items to lend.");
        
      } else if (available == true) {
        ui.printCurrentDay(admin);
        Member borrower = ui.selectMember(members, "Select the borrowing member.");
        
        int start = ui.getIntInput("Enter start day of lending contract: ");
        if (start < admin.getDay()) {
          ui.print("You can't start the contract before the current day.");
          return;
        }

        int duration = ui.getIntInput("Enter duration of lending contract in days: ");
        int cost = item.getPrice();

        int total = cost * (duration + start);

        if (borrower.getBalance() >= total) {
          borrower.deductBalance(total);
          Contract contract = new Contract(start, (duration + start), owner, 
                              borrower, item, total);
          owner.addContract(contract);
          item.addContract(contract);
          // check the current day and the start day of the contract to set the availability
          item.updateAvailability(available, admin);
          
          ui.print("");
          ui.print(borrower.getName() + " has borrowed the " + item.getName() + " from " 
                  + owner.getName() + " for " + duration + " days.");
        } else {
          ui.print(borrower.getName() + " has insufficient funds to borrow the " + item.getName());
        }
      } else {
        ui.print("Item is not available.");
      }
    } catch (Exception e) {
      ui.printError();
    }
  }
}
