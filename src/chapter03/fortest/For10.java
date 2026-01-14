package chapter03.fortest;

public class For10 {

	public static void main(String[] args) {

		for (int a=1; a<=3; a++)
		{
			String job = "";
			int gold = 0;
			
			if(a == 1)
			{
				job = "전사";
				gold = 1000;
			}
			else if(a == 2)
			{
				job = "마법사";
				gold = 1500;
			}
			else
			{
				job = "궁수";
				gold = 1200;
			}
			System.out.println("===" + job + "===");
			
			int total=0;
			//int sum=0;
			for (int level =1; level<=4; level++)
			{ 
				
				//sum += gold; 
				//total += sum;
				int sum = level*gold;
				total += sum;
				System.out.println("레벨 " + level  + " -> "+ (level+1) + ": " + (sum) + "골드" + "," + " 누적: " +(total));
			}
			System.out.println(job + "총 획득 골드: " + total);
			System.out.println();
		}
		System.out.println("게임 끝! 모험을 즐기세요!");
		
	}

}
