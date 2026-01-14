package chapter03.switchTest;

public class SwitchCase05 {

	public static void main(String[] args) {

		int num = (int)(Math.random()*10)+1; 
		/*System.out.println(num); 0~10에서 까지 랜덤으로 숫자를 하나 가져옴, 
		(Math.random()*10)+1 -> 1에서부터 10*/
		
		switch (num) {
		case 1:
		case 2:
		case 3:{
			System.out.println("점수를 획득하지 못했습니다.");
			break;
		}
		default:
			System.out.println(num + "점수를 획득했습니다.");
		}
	}

}
