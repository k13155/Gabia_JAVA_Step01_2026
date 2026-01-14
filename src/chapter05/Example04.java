package chapter05;

public class Example04 {
	/* 내 풀이
	public double calculateAverage(int[] a) {
		
		int max = 0;
		
		for(int i=0; i < a.length; i++)
		{
			max += a[i];
		}
		
		double result = (double)max / (a.length);
		return result;
		
	}*/
	
	// 귤쌤 풀이
	public double calculateAverage(int[] array)
	{
		int sum=0;
		
		for(int num:array)
		{
			sum += num;
		}
		
		System.out.println("합계: " + sum);
		double avg = (double)sum/array.length;
		
		return avg;
	}

	//총점을 구한 후 평균을 구하여 평균을 리턴하기
	public static void main(String[] args) {
		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);

	}

}
