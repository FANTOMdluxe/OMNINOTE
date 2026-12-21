package take1;



import java.time.LocalDate;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;

public class Note{
	static void print(Object msg){
		System.out.print(msg);
	}
	static void bOpen(){
		print("\033[1m");
	}
	static void bClose(){
		print("\033[0m");
	}
	static void clr(){
		print("\033[H\033[2J");
	}
	
	private int noteId;
	public void setnid(int id){
		this.noteId = id;
	}
	public int getnid(){
		return this.noteId;
	}


	private String noteText;
	private String noteTitle;
	private LocalDate noteDate;
	public LocalDate getDate(){
		return this.noteDate;

	}
	public void setDate(LocalDate date){
		this.noteDate = date;
	}


	private int userId;

	public Note( String title,String text){
		this.noteTitle= title;
		this.noteText = text;
		this.noteDate = LocalDate.now();

	}
	
	public void setuid(int id){
		this.userId = id;
	
	}
	public int getuid(){
		return this.userId;
	}
	public String getBody(){
		return this.noteText;

	}
	public String getTitle(){
		return this.noteTitle;
	}
	public void setTitle(String title){
		this.noteTitle=title;
	}

	public void viewNote(int userId, int noteId){}
	
	public static void editNote(Credential crd){

	}



	public void deleteNote(int userId, int noteId){}

	public void show(){

		System.out.print("\033[H\033[2J");

		System.out.println("\033[1m" +"Title: " +this.noteTitle+"\t\t");
		System.out.println("\nBody: " + this.noteText);
		System.out.println("\n\n"+ this.noteDate+"\033[0m");
		Scanner sc =new Scanner(System.in);
		sc.nextLine();
	}
	public static void data(){
		System.out.print("\033[H\033[2J");
		System.out.println("feature in progress");
		Scanner sc = new Scanner(System.in);
		sc.nextLine();


	}
	public char delShow(){

		System.out.print("\033[H\033[2J");

		System.out.println("\033[1m" +"Title: " +this.noteTitle+"\t\t");
		System.out.println("\nBody: " + this.noteText);
		System.out.println("\n\n"+ this.noteDate+"\033[0m\\n\n\n");
		System.out.print("Do you really want to delete this note?[y/n/default is no]");
		Scanner sc =new Scanner(System.in);
		String output = sc.nextLine();
		if(output.length()==1){
			return output.charAt(0);
		}else{
			return 'n';
		}
	}
	public boolean editIt(){
		System.out.print("\033[H\033[2J");
		System.out.println("\033[1m" +"Title: " +this.noteTitle+"\t\t");
		System.out.println("\nBody: " + this.noteText);
		System.out.println("\n\n"+ this.noteDate+"\033[0m\\n\n\n");
		System.out.print("Do you really want to edit this note?[y/n/default is no]");
		Scanner sc =new Scanner(System.in);
		String output = sc.nextLine();
		boolean result =false;
		if(output.length()==1){
			if(output.charAt(0)=='y'){
				System.out.print("Do you want to edit the title?[y/n/default is no]");
				String ans1Edit = sc.nextLine();
				if(ans1Edit.length()==1){
					if(ans1Edit.charAt(0)=='y'){
						bOpen();
						System.out.print("Title: ");
						bClose();
						
						String hmm =sc.nextLine();
						while(hmm.length()==0){
							System.out.println("Invalid title. Please enter a valid title");
							bOpen();
							System.out.print("Title: ");
							bClose();
							hmm = sc.nextLine();
						}
						this.setTitle(hmm);
						result = true;

						

					}
				System.out.print("Do you want to edit the Body?[y/n/default is no]");
				ans1Edit = sc.nextLine();
				if(ans1Edit.length()==1){
					if(ans1Edit.charAt(0)=='y'){
						bOpen();
						System.out.print("Body: ");
						bClose();
						this.noteText= sc.nextLine();
						result =true;

						

					}

				}
			//	System.out.println("work in progress");
				}

			}
		}
		return result;

	


	}


}
