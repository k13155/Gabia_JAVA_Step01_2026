package chapter03.fortest;

public class For08 {

	public static void main(String[] args) {
		
		for(int i=2; i<=9; i++)
		{
			System.out.print("["+i+"단]" +"\t");
		}
		System.out.println();
		
		for(int i=1; i<=9; i++) //행
		{
			for(int j=2; j<=9; j++) //열
			{
				System.out.print(j+"x"+i+"="+(j*i)+"\t");
			}
			System.out.println();
		}

	}

}
