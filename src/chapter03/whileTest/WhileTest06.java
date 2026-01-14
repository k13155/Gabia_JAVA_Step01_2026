package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest06 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int num, cnt=0, sum=0;
		double avg;
		
		while(true)
		{
			System.out.println("숫자를 입력하세요(stop->0): ");
			num=scan.nextInt();
		
			if(num==0)
			{
				break;
			}
			cnt++;
			sum+=num;
			
			
		}

		avg=(double)sum/cnt; //
		
		//입력된 숫자의 갯수, 총합, 평균
		System.out.print("입력된 숫자의 갯수: " + cnt + "\n");
		System.out.print("입력된 숫자의 합계: " + sum + "\n");
		System.out.printf("입력된 숫자의 평균: %.3f", avg);
		//print'f' -> c언어의 포맷, .3f는 소숫점 3번째까지만 읽는다
		
		
	}

}
