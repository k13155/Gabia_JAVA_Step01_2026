package chapter05;

public class FuncTest_07 {
	
	public static void swap(int x, int y) {
							//  5,     4
		//교체 알고리즘
		int temp = x; // temp에 x값이 들어가서 temp는 5라는 값이 들어감
			   x = y; // x에 y값이 들어가서 x에는 4라는 값이 들어감
			   y = temp; // y에 temp값이 들어가서 y에는 5라는 값이 들어감

		System.out.println("swap() 결과값: x=" + x + ", y=" + y);

	}//

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		
		System.out.println("swap()호출전 a:" + a + ", b:" + b);
		System.out.println("----------------------");
		
		swap(a, b); //call by Reference
		System.out.println("----------------------");
		System.out.println("swap()호출후 a:" + a + ", b:" + b);

	}

}
