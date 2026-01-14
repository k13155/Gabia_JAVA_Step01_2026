package chapter02;

public class ArithTest_05 {

	public static void main(String[] args) {
		// 전위연산
		System.out.println("===전위연산===");
		int gameScore = 150;
		
		//#1 ++gameScore => gameScore=gamescore+1;
		int lastScore1 = ++gameScore;
		System.out.println(lastScore1); //151
		System.out.println(gameScore); //151
		System.out.println("-----------------");
		
		//#1 --gameScore => gameScore=gamescore-1;
		int lastScore2 = --gameScore;
		System.out.println(lastScore2); //150
		System.out.println(gameScore); //150
		System.out.println("-----------------");

		// 후위연산
		System.out.println("===후위연산===");
		
		//#2 gameScore++ => gameScore=gamescore+1;
		int lastScore3 = gameScore++;
		System.out.println(lastScore3); //150 //gameScore가 넘어오고 나서 더하기 때문에 lastScore는 150
		System.out.println(gameScore); //151 //gameScore가 남아있는 상태에서 더하기 때문
		System.out.println("-----------------");
		
		//#2 --gameScore => gameScore=gamescore-1;
		int lastScore4 = gameScore--;
		System.out.println(lastScore4); //151
		System.out.println(gameScore); //150
		System.out.println("-----------------");

		
	}

}
