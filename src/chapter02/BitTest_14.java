package chapter02;

import java.util.Scanner;

public class BitTest_14 {

	public static void main(String[] args) {
		// 키보드 입력값 받기
		
		Scanner scan=new Scanner(System.in); //Scanner도 클래스이고 scan은 Scanner의 옵션을 전무 쓸 수 있다 new는 scan이 Scanner에서 필요한걸 가져와서 쓸때 저장공간을 늘려주는것
		
		System.out.println("첫번쨰 숫자 입력: "); 
		int num1=scan.nextInt();// 실행해보면 첫번째 숫자 입력하라 나오고 거기에 숫자를 기입하면 num1에 들어가는 구조

		System.out.println("두번쨰 숫자 입력: ");
		int num2=scan.nextInt();
		
		//System.out.println(num1); num1에 숫자가 제대로 들어왔는지 확인용
		//System.out.println(num2); num2에 숫자가 제대로 들어왔는지 확인용
	
		int andResult=num1 & num2;
		int orResult=num1 | num2;
		int xorResult=num1 ^ num2;
		
		System.out.println("비트 AND 결과: "+ andResult);
		System.out.println("비트 OR 결과: "+ orResult);
		System.out.println("비트 XOR 결과: "+ xorResult);
	
	}

}
