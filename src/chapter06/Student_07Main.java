package chapter06;

public class Student_07Main {

	public static void main(String[] args) {

		// 기본생성자를 이용한 student1 객체 생성
		Student_07 student1 = new Student_07();

		// 이름 주소를 입력하고 출력 (showStudentInfo)
		student1.setStudentName("구름");
		student1.setAddress("종로구");
		student1.showStudentInfo();
		
		System.out.println();
		// 오버로딩 생성자를 이용한 이름 주소 초기화 student2
		Student_07 student2 = new Student_07("쿠모", "시청");
		
		// 출력(showStudentInfo)
		student2.showStudentInfo();
		
		System.out.println();
		// getter / setter를 이용한 초기화 student3
		Student_07 student3 = new Student_07();
		student3.setStudentName("클라우드");
		student3.setAddress("일산동구");
		
		//출력(showStudentInfo)
		student3.showStudentInfo();
		
		//getStudentName / getAddress
		System.out.println("학생이름: " + student3.getStudentName());
		System.out.println("주소: " + student3.getAddress());
	}

}
