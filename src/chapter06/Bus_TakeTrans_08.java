package chapter06;

import java.security.PublicKey;

public class Bus_TakeTrans_08 {

	public static void main(String[] args) {

		// 학생 2명 생성(studentJames, studentTom)
		Bus_StdInfo studentJames = new Bus_StdInfo("James", 20000);
		Bus_StdInfo studentTom = new Bus_StdInfo("Tom", 23000);

		// studentJames가 bus100번 버스 타기
		
		/* 내 풀이
		   Bus bus = new Bus();
		  
		   int busNumber = 100; 
		   
		   Bus studentJames = new Bus();
		 */

		Bus bus100 = new Bus(100);
		studentJames.takeBus(bus100);

		// 학생잔액 확인
		studentJames.showInfo();

		// 버스 수입
		bus100.showinfo();

		System.out.println("-------------------------------");
		
		// studentTom이 bus100번 버스 타기
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999);

		// 학생잔액 확인
		studentTom.showInfo();

		// 버스 수입
		bus999.showinfo();
		
		System.out.println("-----------------------------");
		
		// studentJame가 2호선 지하철 타기
		Bus_Subway subwayGreen = new Bus_Subway("2호선");
		studentJames.takeSubway(subwayGreen);
		studentTom.takeSubway(subwayGreen);
		
		// 학생잔액 확인
		studentJames.showInfo();
		studentTom.showInfo();
		
		// 지하철 수입
		subwayGreen.showinfo();
		
		System.out.println("-----------------------------");
		
		Bus_Subway subwayOrange = new Bus_Subway("3호선");
		studentTom.takeSubway(subwayOrange);
		
		studentTom.showInfo();
		
		subwayOrange.showinfo();

	}

}
