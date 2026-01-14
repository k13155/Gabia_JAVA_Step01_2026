package chapter04;

public class ArrayTest05 {

	public static void main(String[] args) {

		char[] alpa = new char[26];
		char ch = 'A'; 
		
		// 내 풀이
		for(int i=0; i<alpa.length; i++)
		{
			ch++;
			System.out.print(ch);
		}
		
		
		/*// 쌤 풀이 1
		for(int i=0; i<alpa.length; i++)
		{
			alpa[0]=ch;
			ch++;
			System.out.print(alpa[0]+ " ");
		}

		/* 쌤 풀이 2
		for(int i=0; i<alpa.length; i++, ch++)
		{
			alpa[0]=ch;
			System.out.println(alpa[0]+ " "]);
		}
		*/
	}

}
