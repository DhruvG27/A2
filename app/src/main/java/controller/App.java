package controller;


import model.Admin;
import view.ConsoleUi;
import view.ConsoleView;
import view.EnglishMenuUi;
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
    ConsoleView ui = new ConsoleUi(); // new SwedishConsoleUi();
    Admin admin = new Admin();

    AdminController adminctrl = new AdminController();
    adminctrl.hardcode(admin, ui);

    MainController mc = new MainController();
    MenuView menu =  new EnglishMenuUi(); //new SwedishMenuUi();
    mc.run(admin, ui, menu);
  }
}
