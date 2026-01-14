package chapter01;

public class CharacterType_09 {

	public static void main(String[] args) {
		// A:65, a:97 => ASCII(아스키) 코드 : 컴퓨터가 문자를 숫자로 표현한 방식
		
		int a=65;
		System.out.println(a);
		System.out.println("사칙연산: "+(a+10));
		
		System.out.println("---------------")
		;
		System.out.println((char)a); // 명시적 형변환 => char: 정수가 문자로 변환
		System.out.println((char)(a+1));
		System.out.println("---------------");
		
		int b=66;
		System.out.println((char)b);
		System.out.println((char)(b+1));
		System.out.println("---------------");

		int c=122;
		System.out.println(c);
		System.out.println((char)c);
		System.out.println((char)(c+1));
		
		
		
	}

}
