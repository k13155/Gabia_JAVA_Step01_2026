package chapter03.fortest;

public class For07 {

	public static void main(String[] args) {
		
		//2중 for문
		for(int i=2; i<10; i++)
		{
			for(int j=1; j<10; j++)
			{
				System.out.println(i+"X"+j+"="+(i*j));
			}// in for -> j가 9까지 돌고나면 i가 1씩 증가함
			System.out.println("=============================");
		}//out for -> i가 9까지 다 돌고나야 빠져나옴

	}//main

}
