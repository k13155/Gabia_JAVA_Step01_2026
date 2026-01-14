package chapter01;

public class characterType_08 {

	public static void main(String[] args) {
		// Character(문자) Type(char)
		// Java, C# -> 2byte(16bit) -> UTF-16 (한글, 이모지를 깔끔하게 띄워줌)
		// C, C++ -> 1byte(8bit) -> UTF-8 (한글, 이모지를 띄워줄 수 있지만 무언가 처리를 해줘야함) 메모리를 절약해서 사용되기 때문에 처리가 빠르다
		
		char ch1='한';
		char ch2='\uD55c';
		
		System.out.println("ch1: "+ ch1);
		System.out.println("ch2: "+ ch2);
		
		char str1='A'; //단일 문자
		System.out.println("str1: "+ str1);
		
		//객체
		String str2="Hello Java"; //문장(배열), String은 클래스로 일반적인 타입은 아니다
		System.out.println("str2:"+ str2);
		//System.out.println("str2:"+ str2.); st2뒤에 .을 찍으면 str2가 객체로 바뀌면서 String에 관한 내용을 골라 쓸수있다
		
		String str3="w"; //String으로 한글자만 사용한다고 용량을 많이 쓰지 않아서 char보단 String을 사용하는걸 추천한다
		System.out.println("str3 " + str3);
		
		

	}

}
