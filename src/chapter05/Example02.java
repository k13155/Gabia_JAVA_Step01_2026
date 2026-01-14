package chapter05;

public class Example02 {
	
	public static int sum(int a, int b)
	{
		int total = a + b;
		return total;
	}
	
	public static void total(int a, int b)
	{
		System.out.println("void 메소드 출력: " + (a + b));
	}
	
	public static void main(String[] args) {

		int num1 = 10;
		int num2 = 20;
		
		//반환값이 있는 메서드
		int result=sum(num1, num2);
		System.out.println("반환값 출력: " + result);
		
		//반환값이 없는 메서드
		total(num1, num2); //void 메소드 출력: 30
	
	
	}//main

}//class

//----------------------------------------------------------------------------

/* 내 풀이
 * static을 사용하지 않을경우 Example02 sum = new Example02(); 창조변수를 선언후
 * int result = sum2.sum1(num1,num2);를 써줘야 한다.
public int sum1(int a, int b) 
{
	int total = a + b;
	return total;
}

public static void total(int a, int b) // void가 있으면 반환할 수 없다
{
	int c = a + b;
	System.out.println("void 메소드 출력: " + c);
}

public static void main(String[] args) {

	int num1 = 10;
	int num2 = 20;
	
	//반환값이 있는 메서드
	Example02 sum2(창조변수) = new Example02();
	int result=sum2.sum1(num1, num2);
	System.out.println("반환값 출력: " + result);
	
	//반환값이 없는 메서드
	total(num1, num2); //void 메소드 출력: 30
	*/
