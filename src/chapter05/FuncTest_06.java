package chapter05;

import java.util.Scanner;

public class FuncTest_06 {
	
	public static String EduStep(int edu) { //String이 반환값 int edu는 가(값이 없는) 매개변수
		
		String step="";
		
		switch (edu)
		{
		case 1: 
			step="초급";
			break;
		
		case 2: 
			step="중급";
			break;
			
		case 3: 
			step="고급";
			break;
			
		default:
			System.out.println("잘못 입력하셨습니다.");
			step="0";
		}//switch
		
		//---------------------------------------------
		return step;
		
	}//EduStep

	public static void main(String[] args) {
		
		//매개변수를 Scanner로 입력 받아서 사용 number

		Scanner scan = new Scanner(System.in);
		System.out.print("숫자를 입력하시오:");
		int number = scan.nextInt();
		
		String step = EduStep(number); //실제 값이 들어있는 매개변수
		System.out.println("현재 수업 단계는 " + step + "단계입니다.");

	}

}
