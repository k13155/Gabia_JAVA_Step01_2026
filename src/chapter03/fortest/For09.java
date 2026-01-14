package chapter03.fortest;

public class For09 {

	public static void main(String[] args) {
		
		System.out.println("===연필===");
		for(int num1=1; num1<=5; num1++)
		{
			System.out.println("연필 "+ num1 +"개: " + (num1*500)+"원");
		}
		System.out.println();
		
		System.out.println("===공책===");
		for(int num2=1; num2<=5; num2++)
		{
			System.out.println("공책 "+ num2 +"개: " + (num2*1000)+"원");
		}
		System.out.println();
		
		System.out.println("===지우개===");
		for(int num3=1; num3<=5; num3++)
		{
			System.out.println("지우개 "+ num3 +"개: " + (num3*300)+"원");
		}
		//학생들이 푼걸 보고 만든것
		
		System.out.println("------------------------------------------");

		System.out.println("===연필===");
		for(int j=1; j<=3; j++)
		{
			if(j==1) 
			{
				for(int a=1; a<=5; a++)
				{
					System.out.println("연필 "+a+"개:"+(a*500)+" 원");
				}
			}
			else if(j==2)
			{
				System.out.println();
				System.out.println("===공책===");
				for(int b=1; b<=5; b++)
				{
					System.out.println("공책"+b+"개:"+(b*1000)+" 원");
				}
			}
			else 
			{
				System.out.println();
				System.out.println("===지우개===");
				for(int c=1; c<=5; c++)
				{
					System.out.println("지우개" + c + "개:" + (c*300) + " 원");
				}
			}
				
		}
		//원준님걸 보고 기억을 더듬으면서 만든것
		
		
		System.out.println("-------------------------------------------");
		
System.out.println("=== 연필 ===");
		
		for(int j = 1; j <=3; j++) {
			if (j == 1) {
				
				for(int i = 1; i<=5; i++) {
				System.out.println("연필 " + i + "개: " + (i*100) + "원");
			}//for out
			
			
		}//if out
         else if(j == 2){
				System.out.println();
				System.out.println("=== 공책 ===");
				for(int i = 1; i<=5; i++) {
					System.out.println("공책 " + i + "개: " + (i*1000) + "원");
			    }
			}
		 
         else{
        	    System.out.println();
				System.out.println("=== 지우개 ===");
				for(int i = 1; i<=5; i++) {
					System.out.println("지우개 " + i + "개: " + (i*300) + "원");
			}
			
			}
			
		}
		//원준님 코딩
		
		System.out.println("----------------------------------");
		
		for (int item = 1; item <= 3; item++) //3가지 상품
		{
			// 상품 종류 결정
			String name = "";
			int price = 0;
			
			if (item == 1)
			{
				name = "연필";
				price = 500;
			}
			else if (item == 2)
			{
				name = "공책";
				price = 1000;
			}
			else
			{
				name = "지우개";
				price = 300;
			}
			
			System.out.println("===" + name + "===");
			
			// 개수별 가격 출력
			for (int count = 1; count <= 5; count++)
			{
				System.out.println(name + " " + count + "개: " +(price*count) + "원");
			}
			System.out.println();
		}
		// 귤쌤 풀이
	}

}
