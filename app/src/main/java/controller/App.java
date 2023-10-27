package controller;

import java.util.ArrayList;
import model.Admin;
import model.Contract;
import model.Item;
import view.ConsoleUi;
import view.MenuUi;

/**
 * Responsible for starting the application.
 */
public class App {

  /**
   * Application starting point.
   *
   * @param args command line arguments.
   */
  public static void main(String[] args) {
    ConsoleUi ui = new ConsoleUi();
    Admin admin = new Admin("Tobias", "tobias@gmail", "87868769797", 5000,
        new ArrayList<Item>(), new ArrayList<Contract>(), "tobias", "tobias1234");

    AdminController adminctrl = new AdminController();
    adminctrl.hardcode(admin, ui);

    MainController mc = new MainController();
    MenuUi menu = new MenuUi();
    mc.run(admin, ui, menu);
  }
}
