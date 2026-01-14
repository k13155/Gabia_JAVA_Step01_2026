package chapter03.ifTest;

import javax.swing.JOptionPane;

public class if_06 {

	public static void main(String[] args) {
		
		// 데이터셋
		
		String ID = "soldesk";
		int PW = 251216;
		
		//고객
		String id=JOptionPane.showInputDialog("아이디: ");
		
		if(ID.equals(id)) 
		{
			//비밀번호
			int pass=Integer.parseInt(JOptionPane.showInputDialog("비밀번호"));
			if(PW==pass)
			{
				System.out.println(ID + "님 환영합니다.");
			}
			else
			{
				System.out.println("비밀번호가 일치하지 않습니다.");
			}
		}
		else
		{
			System.out.println("일치하는 아이디가 없습니다.");
			
		}

	}

}
/*
  String ID = "soldesk"의 ID와 String id=JOptionPane.showInputDialog("아이디: ");
  각각의 변수방이 갖고있는 정보를 비교해보고 
  ID의 변수방이 갖고있는 정보와 id의 변수방이 갖고있는 정보가 같으면
  if문안에 있는 if을 실행하고 서로의 정보가 다르면 else문을 실행하게 된다.
  */
  