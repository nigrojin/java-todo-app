import java.util.Scanner;

// 명령어 처리기
public class CommandHandler {

  private Controller controller;
  private Scanner scanner;

  public CommandHandler(Controller controller, Scanner scanner) {
    this.controller = controller;
    this.scanner = scanner;
  }

  public void run() {
    // 초기화면
    controller.listTasks();

    while (true) {
      // 사용자 입력으로부터 명령어/인자를 추출합니다
      System.out.print("todo> ");
      String userInput = scanner.nextLine().trim();
      String[] parsedInput = userInput.split(" ", 2);
      String command = parsedInput[0];
      String arg = parsedInput.length > 1 ? parsedInput[1] : "";

      try {
        switch (command) {
          case "list":
            controller.listTasks();
            break;
          case "add":
            controller.addTask(arg);
            break;
          case "pass":
            controller.updateTask(Integer.parseInt(arg));
            break;
          case "drop":
            controller.dropTask(Integer.parseInt(arg));
            break;
          case "exit":
            System.out.println("앱을 종료합니다");
            return;
          default:
            System.out.println("잘못된 명령어");
        }
      } catch (Exception e) { // 앱에서 발생한 모든 예외를 처리하는 부분
        System.out.println("❗️오류: " + e.getMessage());
      }
    }
  }
}