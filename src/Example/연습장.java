package Example;

import java.util.Scanner;

public class 연습장 {

	public static void main(String[] args) {
	/*	
		Scanner scan = new Scanner(System.in);
		System.out.println("메세지를 입력하세요 :");
		System.out.println("종료하려면 no를 입력하세요 :");
		
		String inputString;
		
		do
		{
			System.out.println("> ");
			inputString = scan.nextLine();
			System.out.println(inputString);
		}while(!inputString.equals("no"));
		
		System.out.println();
		System.out.println("프로그램 종료");*/
		
		Scanner scan = new Scanner(System.in);
		System.out.println("숫자를 입력하시오: ");
		int num = scan.nextInt();
		int total=1;
		
		while(num>0)
		{
			total *= num;
			num--;
		}
		System.out.println("팩토리얼의 값: " + total);
	}

}
