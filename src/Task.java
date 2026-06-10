public class Task {

  // 할일의 이름
  private String name;
  // 완료 여부 (기본값을 false로 설정)
  private boolean completed = false;

  public Task(String name) {// 생성자에 이름만 전달합니다
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public boolean getCompleted() {
    return completed;
  }

  // 완료 상태로 바꾸는 메서드
  public void done() {
    this.completed = true;
  }
}