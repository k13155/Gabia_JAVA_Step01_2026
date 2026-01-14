package chapter03.fortest;

import java.util.Scanner;

public class For05 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int i;
		System.out.println("0보다 크면서(앤퍼센트) 11보다 작은 숫자를 입력하세요 :");
		int a=scan.nextInt();
		
		if(0<a && a<11)
		{
			for(i=1; i <=a; i++)
			{
				System.out.println("메리-크리스마스");
			}//for
		}//if
		
		else 
		{
			System.out.println("입력 값이 잘 못 되었습니다.");
		}//else
		
		System.out.println("프로그램 종료");

	}//main

}//class
