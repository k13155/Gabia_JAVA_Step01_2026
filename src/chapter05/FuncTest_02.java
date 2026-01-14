package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_02 //heap 영역
{
	
	//메서드
	//int num1, int num2 => 매개변수
	public void sum(int num1, int num2) {
		int sum=num1+num2;
		System.out.println("두 수의 합: " + sum);
	}
	
	//---------------------------------------------------------------

	public static void main(String[] args) //메타스페이스 영역 
	{
		
		int a,b;
		
		a=Integer.parseInt(JOptionPane.showInputDialog("값1"));
		b=Integer.parseInt(JOptionPane.showInputDialog("값2"));
		
		FuncTest_02 obj=new FuncTest_02(); //FuncTest_02를 호출해 올 수 있게끔 해줌	
		obj.sum(a, b);
	}

}
