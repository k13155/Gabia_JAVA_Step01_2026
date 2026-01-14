package chapter06;

public class StudentInfo_06 {

	
	// 멤버변수=필드
	int studentID;
	private String studentName; 
	int grade;
	String address;
	
	/* 
	   private은 다른 클래스에서 이용하지(가져오지) 못하지만
	   getter, setter을 이용하여 가져오는건 가능하다
	*/
	
	//생성자 
	//(계정없이 웹사이트 이용)
	public StudentInfo_06() {
		
	}
	
	//생성자 오버로딩(studentID, studentName, grade, address)
	//(회원가입을 해야 웹사이트 이용)
	public StudentInfo_06(int studentID, String studentName, int grade, String address) {
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

}
