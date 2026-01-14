package chapter03.whileTest;

public class WhileTest01 {

	public static void main(String[] args) {

		while(true) // while문은 break를 무조건 걸어줘야 한다
		{
			int num=(int)(Math.random()*6)+1; //1,2,3,4,5,6
			System.out.println("주사위의 눈: " + num);
			
			if(num==6) //6이 나오면 종료이기 때문에 마지막에 끝나는건 6이다
			{
				break;
			}//if
		}//while
		System.out.println("프로그램 종료");
	}//m

}//c
