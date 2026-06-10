import java.util.ArrayList;
import java.util.List;

// 데이터 관리/접근 객체
public class Todolist {

  // 할일 목록 (데이터)
  private List<Task> tasks = new ArrayList<>();

  // 샘플 데이터 추가하기
  public Todolist() { // 객체가 생성되고 바로 샘플데이터가 추가됩니다
    addTask("밥먹기");
    addTask("여행하기");
    addTask("운동하기");
  }

  // 모든 할일 가져오기
  public List<Task> getAllTasks() {
    return tasks;
  }

  // 할일 추가하기
  public void addTask(String name) {
    // 할일의 이름 검사 (길이 검사)
    if (name.trim().length() < 3) {
      throw new IllegalArgumentException("올바른 이름을 입력하세요");
    }
    // 리스트에 할일 추가 (미완료 상태로 저장합니다)
    Task newTask = new Task(name);
    tasks.add(newTask);
  }

  // 번호에 해당하는 할일 삭제하기
  public void removeTask(int num) {
    // 번호로부터 인덱스 구하기
    int index = num - 1;
    // 유효하지 않은 숫자인 경우
    if (index < 0 || index >= tasks.size()) {
      throw new IllegalArgumentException("항목이 존재하지 않습니다");
    }
    // 리스트에서 할일 삭제
    tasks.remove(index);
  }

  // 할일 상태 바꾸기
  public void updateTask(int num) {
    int index = num - 1;
    if (index < 0 || index >= tasks.size()) {
      throw new IllegalArgumentException("항목이 존재하지 않습니다");
    }
    // 상태를 변경할 할일 객체를 먼저 가져옵니다
    Task task = tasks.get(index);
    // 완료상태로 바꾸기
    task.done();
  }
}