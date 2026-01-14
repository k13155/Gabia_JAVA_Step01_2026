package chapter06;

import javax.swing.JOptionPane;

public class SungJuk_01 { 
		
	//멤버 변수(=필드, 속성)
	//private은 같은 class안에서는 보이지만 다른 class에서는 보이지 않는다.
	//private은 메서드를 통해서만 불러올수 있다
	private String std_num;
	private String std_name;
	private int java, oracle, spring;
	
	//생성자
	/*
	public SungJuk_01() {
		// 생략가능한 생성자
	}
	*/
	
	//메서드
	public void Sum() {
		int total = java + oracle + spring;
		System.out.println("총점: " + total);
		
	}
	
	public void Avg() {
		double avg = (double) (java + oracle + spring) / 3;
		System.out.println("평균: " + avg);
	}
	
	//---------------------------------------------------

	public static void main(String[] args) {

		SungJuk_01 rec = new SungJuk_01();
		
		rec.std_num = JOptionPane.showInputDialog("학번");
		rec.std_name = JOptionPane.showInputDialog("이름");
		
		rec.java = Integer.parseInt(JOptionPane.showInputDialog("자바점수"));
		rec.oracle = Integer.parseInt(JOptionPane.showInputDialog("오라클점수"));
		rec.spring = Integer.parseInt(JOptionPane.showInputDialog("스프링점수"));
		
		System.out.println("학번-" + rec.std_num + "|성명-" + rec.std_name + "님의 성적입니다.");
		System.out.println("-----------------------------------------------------------s");
		rec.Sum();
		rec.Avg();
	}

}
