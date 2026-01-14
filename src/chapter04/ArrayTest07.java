package chapter04;

public class ArrayTest07 {

	public static void main(String[] args) {

		//이차원 배열
		int arr[][]=new int[2][3]; // int[2][3] / 2행 3열, 초기화를 하지 않은 것
		int n=0;
		int z=0;
		int arr1[][]= {{1,2,3},{4,5,6}}; //초기화 된것 
		
		for(int i=0; i<arr.length; i++) 
		// arr.length는 행에 해당
		{
			for(int j=0; j<arr[i].length; j++) 
			// arr[i].length는 열에 해당
			{
				n++; //1
				System.out.print((arr[i][j]=n)+" ");
			}
			System.out.println();
		}
		
		System.out.println("-----------------------------");
		System.out.println(arr.length + "행");
		System.out.println(arr[0].length + "열");
		System.out.println("-----------------------------");

		for(int i=0; i<arr1.length; i++) 
		{
			for(int j=0; j<arr1[i].length; j++)
			{
				z++;
				System.out.print((arr1[i][j]=z)+" ");
			}
			System.out.println();
		}
	}

}
