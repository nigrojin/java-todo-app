import java.util.List;

public class View {

  public View() {}

  // tasks: 출력할 할일 목록
  public void showTasks(List<Task> tasks) {

    System.out.println();
    System.out.println("- 할일 목록 🎸");

    // 리스트 출력하기
    for (int i = 0; i < tasks.size(); i++) {
      String name = tasks.get(i).getName(); 
      // 불리언 타입을 아이콘으로 바꾸어 출력합니다
      String status = tasks.get(i).getCompleted() ? "✅" : "";
      // i + 1: 인덱스로부터 숫자 만들기
      System.out.printf("%d. %s %s\n", (i + 1), name, status);
    }

    // 메뉴
    System.out.println("추가: add 할일|완료: pass 번호|삭제: drop 번호|종료: exit");
  }
}