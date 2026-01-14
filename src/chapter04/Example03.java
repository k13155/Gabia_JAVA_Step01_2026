package chapter04;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		// 사용자에게 찾고 싶은 숫자를 1에서부터 10까지 입력 받아,
		// 해당 숫자의 인덱스를 찾아 출력하는 프로그램을 만드세요.
		// 단, 사용자가 입력한 값이 배열 인덱스로 나타낼 수 없는 경우 찾을 수 없다는 문구를 출력하세요.

		int[] numbers = { 10, 3, 2, 1, 4, 8, 7, 9, 5, 6 };
		int target; // 알고싶은 숫자
		int index = -10;
		
		Scanner scan = new Scanner(System.in);
		System.out.println("찾고 싶은 숫자를 1에서 10 사이로 입력하세요: ");
		target = scan.nextInt();
		
		for(int i=0; i < numbers.length; i++)
		{
			if(target == numbers[i])
			{
				index = (i+1); 
				break;
				//target에서 numbers안의 숫자를 찾지 못하면 index의 -10값이 변하지 않는다 
			}
		}
		
		if(index != -10) // index의 값이 변했으면 if문 그대로 빠져나감
		{
			System.out.println(index + "번째에서 " + target + "를(을) 찾음");
		}
		else // index의 값이 변하지않고 그대로 출력되면 else문으로 빠져나감
		{
			System.out.println("데이터베이스에 존재하지 않는 숫자 입니다.");
		}
		
	}

}

// index방을 사용한 코딩테스트를 자주 냄
