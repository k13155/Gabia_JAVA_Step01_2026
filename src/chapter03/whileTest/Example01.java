package chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		/* 사용자가 "no"를 입력하기 전까지 
		계속해서 메시지를 입력받고, 출력하는 프로그램을 만들어보세요.
		(do-while사용)*/
		
		Scanner scan = new Scanner(System.in);
		System.out.println("메세지를 입력하세요: ");
		System.out.println("종료하려면 no를 입력하세요: ");
		
		String inputString;
		
		do
		{
			System.out.println("> ");
			inputString=scan.nextLine();
			System.out.println(inputString);
		}while(!inputString.equals("no")); 
		// equals는 boolean과 같은 의미로 사용되고,inputStfing(내가 작성한 메세지)랑 "no"가 참, 거짓
		//!inputString.equals("no") -> inputString과 no가 같다 / !가 붙으면 inputString 과 no가 같지 않다

		System.out.println();
		System.out.println("프로그램 종료");
	}

}
