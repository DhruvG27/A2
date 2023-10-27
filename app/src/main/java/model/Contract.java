package model;


/**
 * This is a class Javadoc comment.
 */
public class Contract {

  private int start; // Time
  private int end;
  private transient Member owner;
  private transient Member borrower;
  private Item item;
  private int cost;

  /**
   * This is the contract model.
   *
   * @param start the contract's start
   * @param end the contract's end
   * @param owner the owner of the item
   * @param borrower the borrower of the item
   * @param item the item
   * @param cost the item cost
   */
  public Contract(int start, int end, Member owner, Member borrower, Item item, int cost) {
    this.start = start;
    if (end < start) {
      throw new IllegalArgumentException("End time cannot be before start time");
    }
    this.end = end;
    this.owner = owner.clone();
    this.borrower = borrower.clone();
    this.item = item.clone();
    this.cost = cost;
  }
  

  public int getStart() {
    return start;
  }

  public int getEnd() { //CHange to back time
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
