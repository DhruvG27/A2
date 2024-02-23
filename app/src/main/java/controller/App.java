package controller;


import model.Admin;
import view.ConsoleUi;
import view.MenuUi;
import view.MenuView;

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
    MenuView menu =  new MenuUi(); //new SwedishMenuUi();
    mc.run(admin, ui, menu);
  }
}
