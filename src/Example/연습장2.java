package Example;

import java.util.Scanner;

public class 연습장2 {

	public static void main(String[] args) {

		int[] numbers = { 10, 3, 2, 1, 4, 8, 7, 9, 5, 6 };
		int target; // 알고싶은 숫자
		int index = -10;
		
		Scanner scan = new Scanner(System.in);
		System.out.println("숫자를 입력하시오: ");
		target = scan.nextInt();
		
		for(int i=0; i < numbers.length; i++)
		{
			if(target == numbers[i])
			{
				index = (i+1);
				break;
			}
		}
			
		if (index != -10)
		{
			System.out.println(index +"번쨰에서 " + target +"을(를) 찾음");
		}
		
		else
		{
			System.out.println("숫자를 찾을 수 없습니다.");
		}

	}

}
