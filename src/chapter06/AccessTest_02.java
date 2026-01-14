package chapter06;

public class AccessTest_02 {
	
	//멤버변수=필스
	private int aa; //접근지정자로 현재 클래스에서만 사용 가능
	public int bb; //공용
	int cc; //public 생략
	
	//생성자
	
	
	//메서드
	public void setAa(int aa) {
		this.aa = aa; //this는 멤버변수에 있는걸 뜻함, setAa(int aa)는 aa로 들어가고, aa에서 받은걸 this.aa로 들어감
	}

	public void setBb(int bb) {
		this.bb = bb;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}
	
	public void Disp() {
		System.out.println("aa값: " + aa + " b값: " + bb + " cc값: " + cc);
		
	}

	
	public static void main(String[] args) {

		AccessTest_02 obj = new AccessTest_02();
		
		obj.aa=10;
		//System.out.println(obj.aa);
		
		obj.setAa(20); // 멤버변수 int aa로 들어감
		System.out.println("setAa(20) --> " + obj.aa);

		obj.setBb(30); // 멤버변수 int bb로 들어감
		System.out.println("setBb(30) --> " + obj.bb);
		
		obj.setCc(40); // 멤버변수 int cc로 들어감
		System.out.println("setCc(40) --> " + obj.cc);
		
		obj.Disp();
		
		
	}
	
}
