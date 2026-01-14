package chapter01;

public class ExplicitConversion_10 {

	public static void main(String[] args) {
		//명시적 형변환(캐스팅)
		int iNum=100;
		//byte bNum=iNum; 100이 byte로 들어가려는게 아니라 int의 크기가 byte로 넣으려 하는거라 에러가 남
		byte bNum=(byte)iNum;
		System.out.println(bNum);
		
		//잘못된 캐스팅
		int iNum2=1000;
		byte bNum2=(byte)iNum2;
		System.out.println(bNum2); //유실된 결과값(손실값), 출력은 되지만 byte가 1000이라는 숫자를 담지 못해서 손실된 값이 나옴
		System.out.println("----------------------");
		
		double dNum1=1.2;
		float fNum1=0.9f;
		
		int iNum3=(int)(dNum1+fNum1); //1.2+0.9 = 2.1 => 2 int는 정수기 때문에 0.1은 소실되버린다
		int iNum4=(int)dNum1+(int)fNum1; //1+0 = 1

		System.out.println(iNum3);
		System.out.println(iNum4);
		
	}

}
