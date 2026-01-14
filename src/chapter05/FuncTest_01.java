package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_01 {
	
	//메서드
	//int num1, int num2 => 매개변수
	public static void sum(int num1, int num2) {
		int sum=num1+num2;
		System.out.println("두 수의 합: " + sum);
	}
	
	//---------------------------------------------------------------

	public static void main(String[] args) {
		
		int a,b;
		
		a=Integer.parseInt(JOptionPane.showInputDialog("값1"));
		b=Integer.parseInt(JOptionPane.showInputDialog("값2"));
		
		/*
		int sum=a+b;
		System.out.println("두 수의 합: " + sum);
		 */
		
		sum(a,b);
		
		/*
		   sum안의 객체가 a또는 b하나만 있거나
		   int형이 아닌 다른 double이나 String일경우 에러가 뜬다
		 */
	}

}
