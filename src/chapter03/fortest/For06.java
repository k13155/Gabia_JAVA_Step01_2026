package chapter03.fortest;

import java.util.Scanner;

public class For06 {

	public static void main(String[] args) {
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요
		
		int i, num=0;
		
		for(i=1; i<=100; i++)
		{
			if(i % 3 == 0)
			{
			num+=i;
			System.out.print(i +" ");
			}
		}
		System.out.println();
		System.out.println("3의 배수의 합 :" + num);

		System.out.println("--------------------------------");
		
		int num2;
		int total = 0;
		
		for(num2=1; num2<=100 ; num2++) {
			
			if(num2 % 3 == 0) {
				total+=num2;
			}//if
		}//for
		System.out.println("1부터 100까지의 수 중에서 3의 배수의 합은" + total + "입니다.");
		
		System.out.println("---------------------------------");
		}

}


