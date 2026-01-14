package chapter02;

public class Example08 {

	public static void main(String[] args) {
		/*
		 * 1. 피자는 총 5판이 있고, 한 판당 8조각입니다.
		 * 2. 친구는 12명입니다.
		 * 3. 친구 한 명당 먹을 수 있는 피자 조각 수를 계산하세요.
		 * 4. 남는 피자 조각 수를 계산하세요.
		 * 5. 결과를 출력하세요.
		 */
		int a=5;
		int b=8;
		int c=12;
		
		int result1 = (a * b) / c;
		System.out.println("한 사람당 먹을 수 있는 피자 조각의 수 :" +result1);
		float result2 =(float) (a * b) % c;
		System.out.println("남은 피자 조각 수 :" +result2);
		
		/*
		 *  //총 피자 조각 수
		 *  int totalSlices = a * b;
		 *  
		 *  //친구 한 명당 먹을 수 있는 피자 조각
		 *  int slicePerFriend = totalSlices / c;
		 *  System.out.println("한 사람당 :" + sliceperFriend + "조각");
		 *  
		 *  //남는 피자 조각
		 *  int leftOver = totalSlices % friend;
		 *  System.out.println("남는 조각 :" + leftOver + "개");
		 */
		
		
		
		

	}

}
