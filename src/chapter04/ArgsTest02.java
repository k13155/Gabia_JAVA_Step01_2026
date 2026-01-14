package chapter04;

public class ArgsTest02 {

	public static void main(String[] args) {
		// 배열의 선언
		int a[] = new int[5];
		
		int[] b; //fixed length
		
		b=new int[5]; 
		/* int a[] = new int[5];는 정해놓고 코딩을 하는거고
		   b=new int[5];는 나중에 선언해 놓은거라 수정하기 편하다
		 */
		
		args=new String[2];
		args[0]="10";
		args[1]="20";
		
		String sum=args[0]+args[1];
		System.out.println("문자열의 병합: " + sum);
		
		int aVal;
		int bVal;
		
		if(args.length == 2)
		{
			aVal=Integer.parseInt(args[0]); //10 
			bVal=Integer.parseInt(args[1]); //20
			//-> 여기서 Integer을 쓴 이유는 위에 sum=args[0]+args[1]을 String이라고 선언했기 때문에 
		}
		
		else
		{
			aVal=0;
			bVal=0;
		}
			
		System.out.println("-------------------------");
		int Total=aVal+bVal;
		System.out.println("산술연산: " +Total);
	}

}
