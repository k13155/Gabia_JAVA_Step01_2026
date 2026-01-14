package chapter03.switchTest;

public class SwitchCase01 {

	public static void main(String[] args) {

		int ranking=5;
		char medalColor;
		
		/*if연산자는 조건을 복잡하게 할수있지만 switch(key)는 조건을 복잡하게 가져갈 수 없다, 
		switch에서 key가 조건문 ex)요일, 날짜 등등..*/
		
		switch (ranking) {
		case 1: {
			medalColor='G';
			break;
			
		}
		case 2: {
			medalColor='S';
			break;
			
		}
		case 3: {
			medalColor='B';
			break;
		}
		
		default/*else*/:
			medalColor='A';
		}
		
		System.out.println(ranking + "등 메달은" + medalColor + "입니다.");
	}

}
