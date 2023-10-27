package controller;

import model.Admin;
import model.Contract;
import model.FileLoader;
import model.Item;
import view.ConsoleUi;
import view.MenuUi;

import java.util.ArrayList;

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

    FileLoader loader = new FileLoader("abc.json");
    AdminController adminctrl = new AdminController(loader);
    adminctrl.hardcode(admin, ui);

    MainController mc = new MainController(loader);
    MenuUi menu = new MenuUi();
    mc.run(admin, ui, menu);
  }
}
