package chapter03.ifTest;

public class if_01 {

	public static void main(String[] args) {
		// 삼항연산자 -> 조건이 1~3개일 경우 사용
		//String str = age >= 8 ? "학교에 다닙니다." : "학교를 다니지 않습니다."
		
		//#1 if -> 조건이 3개 이상 넘어갈떄 사용
		int age=5;
		
		if(age>=8) {
			
			System.out.println("학교에 다니니다.");
		}
		System.out.println("학교를 다니지 않습니다.");
		System.out.println("------------------");
	
		//#2 if
		int age2=10;
		
		if(age2>=8) 
		{	
			System.out.println("학교에 다니니다.");
		}
		
		else //그밖에
		{
			System.out.println("학교를 다니지 않습니다.");
		}
		
		System.out.println("------------------");
		
	}

}

