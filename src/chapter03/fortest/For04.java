package chapter03.fortest;

import java.util.Scanner;

public class For04 {

	public static void main(String[] args) {

		System.out.println("===0부터 100까지의 수중 홀수의 합을 출력===");
		
		int num, total=0;
		
		Scanner scan = new Scanner(System.in);
		
		for(num=1; num<=100 ; num++)
		{
			if(num % 2 == 0)
			{
				//break;를 걸어버리면 밑으로 빠져나가서 출력되지만
				continue; //continue;를 걸어버리면 다시 올라가라는 뜻이다
			}
			System.out.print(num + " ");
			total+=num;
		}
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합 :" +total);
		
		System.out.println("--------------------------------------");
		
		int n, sum=0;
		
		for(n=1; n<=100; n+=2)
		{
			System.out.print(n + " ");
			sum+=n;
		}
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합 :" +sum);
		
		System.out.println("---------------------------------------");
		
		int n2, hap=0;
		for(n2=1; n2<=100 ; n2++)
		{
				if(n2 % 2 ==1) //짝수는 2로 나눳을때 1이 되니까 
				{
					hap+=n2;
				}
				System.out.print(n2 + " "); 
				//이게 if문 안에 들어가면 위에랑 똑같이 홀수만 표기된다 
		}
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합 :" +hap);
	}

}
