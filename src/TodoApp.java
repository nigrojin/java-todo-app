import java.util.Scanner;

public class TodoApp {
  public static void main(String[] args) throws Exception {
    
    //
    Todolist todolist = new Todolist();
    View view = new View();
    Controller controller = new Controller(todolist, view);
    
    //
    Scanner scanner = new Scanner(System.in);
    CommandHandler commandHandler = new CommandHandler(controller, scanner);
    
    commandHandler.run();
    
    scanner.close();
  }
}