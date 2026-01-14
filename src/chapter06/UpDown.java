package chapter06;

import java.util.Random;

public class UpDown {

	//field	
	private int pcnum= new Random().nextInt(50) + 1;
	private int count;
	private String result = "FALSE";
	
	int answer;
	
	public String check(int mynumber) {
		count++;
		if(mynumber < 1 || mynumber>50)
		{
			System.out.println("숫자를 다시 입력하시오");
		}
		else if(mynumber < pcnum)
		{
			System.out.println("UP");
		}
		else if(mynumber > pcnum)
		{
			System.out.println("DOWN");
		}
		else
		{
			System.out.println(count + "회 만에 정답!!");
			result = "SUCCESS";
		}
		return result;
	}
}
