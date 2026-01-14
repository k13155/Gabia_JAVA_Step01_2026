package chapter03.whileTest;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {

		int cnt, num;
		boolean run = true;
		String str = "";
		Scanner scan = new Scanner(System.in);
		
		while(run)
		{
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			
			if(num == 1)
			{
				
				System.out.print("빵 개수 입력 :");
				cnt = scan.nextInt();
				for(int i=0; i<cnt; i++)
				{
					System.out.println("빵" + i + "개");
				}
				System.out.println();
				System.out.println("빵" + (cnt) +"개가 완성 되었습니다.");
				break;
			}
		}
		
/*
		switch(num) 
		{
		case 1:
			System.out.print("빵 개수 입력 :");
			cnt=Integer.parseInt(scan.nextLine());
			
			for(int i=1; i<=cnt; i++)
			{
				System.out.println("빵" + i + "개");
			}
			System.out.println();
			System.out.println("빵" + (cnt) +"개가 완성 되었습니다.");
			break;
			
		case 2:
			System.out.print("빵 개수 입력 :");
			cnt=Integer.parseInt(scan.nextLine());
			System.out.print("종류 선택 :");
			str=scan.nextLine();
			
			for(int i=0; i<cnt; i++)
			{
				System.out.println(str+ "빵" + (i+1) + "개");
			}
			System.out.println();
			System.out.println("요청하신" + str + "의" + cnt +"개가 완성 되었습니다.");
			break;
		
		case 3:
			System.out.println("프로그램 종료");
			run=false;
	
		} */

	}

}
