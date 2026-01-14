package chapter06;

public class Bus_StdInfo {

	// 멤버변수 = 필드
	public String studentName;
	public int grade;
	public int money;
	
	// 생성자
	public Bus_StdInfo() {
		
	}
	
	// 생성자 오버로딩(studentName, money)
	public Bus_StdInfo(String studentName, int money) {
		this.studentName = studentName;
		this.money = money;
	}
	
	// 버스
	public void takeBus(Bus bus) {
		bus.take(1400); // 버스회사 수입
		this.money -= 1400; // 학생의 지출
		
	}
	
	public void takeSubway(Bus_Subway subway) {
		subway.take(1800); // 지하철회사 수입
		this.money -= 1800; // 학생의 지출
		
	}
	
	// 잔액출력
	public void showInfo() {
		System.out.println(studentName + "님의 남은 잔액은 " + money + "만큼 남았습니다.");
	}
	
	
	
}
