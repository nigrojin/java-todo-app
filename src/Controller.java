import java.util.List;

public class Controller {
  
  // 데이터 접근/관리 객체
  private Todolist todolist;
  // 뷰
  private View view;

  public Controller(Todolist todolist, View view) {
    this.todolist = todolist;
    this.view = view;
  }

  // 전체 할일 처리
  public void listTasks() {
    List<Task> tasks = todolist.getAllTasks();
    view.showTasks(tasks);
  }

  // 할일 추가 처리
  public void addTask(String name) {
    todolist.addTask(name);
    List<Task> tasks = todolist.getAllTasks();
    view.showTasks(tasks);
  }

  // 할일 업데이트 처리
  public void updateTask(int number) {
    todolist.updateTask(number);
    List<Task> tasks = todolist.getAllTasks();
    view.showTasks(tasks);
  }

  // 할일 삭제 처리
  public void dropTask(int number) {
    todolist.removeTask(number);
    List<Task> tasks = todolist.getAllTasks();
    view.showTasks(tasks);
  }
}