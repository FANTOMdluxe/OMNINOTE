package take1;
import java.util.Scanner;
import java.time.LocalDate;

class Menu{
	static String options = """

  [1]  Write a note
  [2]  Edit a note
  [3]  View a note
  [4]  Delete a note
  [5]  Notepad ▸
  [6]  Account settings
  [0]  Logout
  [Q]  Quit
		""";



	
        static	 char front(Credential sample){
		Scanner sc = new Scanner(System.in);
		LocalDate listDate = LocalDate.now();
		
		int identity = sample.getId();
		String username = sample.getUser();

		Template.template1(sample);
		System.out.print(options);
		System.out.print("Choose an option: ");
		
		String data = sc.nextLine();
		if(data.length()==0){return '0';}
		char data1 = data.charAt(0);
		
		return data1;		 
	}



}
