package chapter06;

public class Student_07 { 
	//class를 사용하는 이유: 내가 필요할때마다 꺼내쓸수있게 하기위함과 숨기려는 정보는 숨길수있게 하기위해
	
	//멤버변수 (회원정보받는 변수)
	public static final int studentID=1000; 
	//final은 변할 수 없는 값 ex) 이름, 생일, 주민번호
	public String studentName;
	int grade;
	String address;
	
	// 기본 생성자 
	//(회원정보 없이 사용할 수 있는 웹 사이트 / ex)쿠팡 비로그인 주문)
	public Student_07(){
		
	}
	
	// 오버로딩 생성자(String studentName / String address)
	// (회원정보가 있어야만 사용할 수 있는 웹 사이트 / ex)네이버 아이디 등...)
	public Student_07(String studentName, String address) {
		this.studentName = studentName;
		this.address = address;
	}

	// 메서드(getter setter)
	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public static int getStudentid() {
		return studentID;
	}

	public void showStudentInfo() {
		System.out.println(studentName + ", " + address); 
	}
}
