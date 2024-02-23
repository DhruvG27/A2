package model;

/**
 * This is a class Javadoc comment.
 */
public class Contract {

  private int start;
  private int end;
  private Member owner;
  private Member borrower;
  private Item item;
  private int cost;

  /**
   * This is the contract model.
   *
   * @param start    the contract's start
   * @param end      the contract's end
   * @param owner    the owner of the item
   * @param borrower the borrower of the item
   * @param item     the item
   */
  public Contract(int start, int end, Member owner, Member borrower, Item item, int currentDay) {
    checkAndSetStart(start, currentDay);
    checkAndSetEnd(end, start);
    checkAndSetOwner(owner);
    checkAndSetBorrower(borrower, owner, item);
    this.item = item.clone();
    calculateAndSetCost();
  }

  private void checkAndSetStart(int start, int currentDay) {
    if (start < currentDay) {
      throw new IllegalArgumentException("Start time cannot be before current time");
    }
    this.start = start;
  }

  private void checkAndSetEnd(int end, int start) {
    if (end < start) {
      throw new IllegalArgumentException("End time cannot be before start time");
    }
    this.end = end;
  }

  private void checkAndSetOwner(Member owner) {
    if (owner.getItems().isEmpty()) {
      throw new IllegalArgumentException("Owner has no items");
    }
    this.owner = owner.clone();
  }

  private void checkAndSetBorrower(Member borrower, Member owner, Item item) {
    int total = item.getPrice() * (end - start);
    if (borrower.getBalance() >= total) {
      borrower.deductBalance(total);
      owner.addCredits(total);
      this.borrower = borrower.clone();
    } else {
      throw new IllegalArgumentException("Insufficient funds");
    }
  }

  private void calculateAndSetCost() {
    int total = item.getPrice() * (end - start);
    this.cost = total;
  }

  public int getStart() {
    return start;
  }

  public int getEnd() {
    return end;
  }

  public Member getOwner() {
    return owner.clone();
  }

  public Member getBorrower() {
    return borrower.clone();
  }

  public Item getItem() {
    return item.clone();
  }

  public int getCost() {
    return cost;
  }
}
