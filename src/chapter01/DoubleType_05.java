package chapter01;

public class DoubleType_05 {

	public static void main(String[] args) {
		// 실수: float(4byte) -> double(8byte)
		
		float fNum = 3.14f; // 4Byte 실수에서는 float가 double보다 큰 숫자라 f가 붙는다
		double dNum = 3.14; // 8Byte double이 float보다 byte가 크기 때문에 double을 쓰고
		
		System.out.println(
			    ((Object)(dNum)).getClass().getName()
			    ); //타입확인
		
		System.out.println(fNum);
		System.out.println(dNum);
	}

}
