package controller;


import model.Admin;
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
    Admin admin = new Admin();

    AdminController adminctrl = new AdminController();
    adminctrl.hardcode(admin, ui);

    MainController mc = new MainController();
    MenuUi menu = new MenuUi();
    mc.run(admin, ui, menu);
  }
}
