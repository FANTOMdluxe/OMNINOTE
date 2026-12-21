package take1;
import java.util.Scanner;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;

public class Main{


	static void function2(){}
	static void function3(){}

	static void print(Object msg){
		System.out.print(msg);
	}
	static void printn(Object msg){
		System.out.println(msg);
	}
	static void main(String[] args)throws SQLException, ClassNotFoundException{

		Class.forName("org.mariadb.jdbc.Driver");
		
	loop1:while(true){
	

		Credential sample= Credential.start();

		

		print("0\33[H\033[2J");


		loop2:while(true){
			print("\033[H\033[2J");
			char data1 = Menu.front(sample);
	
			switch (data1){
				case '0'-> {continue loop1;}

				case '2'->NoteService.editNote(sample);

				case '1'->NoteService.addNote(sample);
				case '3'-> NoteService.viewNote(sample);
				case '4'-> NoteService.deleteNote(sample);
				case '5'-> Note.data();
				case '6'->{
					if("EXIT"==sample.accountSetting()){
						Template.goodbye(sample);
						return;
					}
				}
					
				
				case 'Q'->{ Template.goodbye(sample);
					return;}	
				default->{

				}
			}

		}
	}

	}
}
