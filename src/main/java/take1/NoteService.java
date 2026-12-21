package take1;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Scanner;


class NoteService{

/*	static String correct(String s,int size){
		if(s.length()<size){
			return String.format("%-"+size+"."+size+"s",s);
		}
		else{
			String temp = String.format("");
		}
	}*/

	static void print(Object msg){
		System.out.print(msg);
	}
	static void printn(Object msg){
		System.out.println(msg);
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

	public static void addNote(Credential crd){
		
		Scanner sc = new Scanner(System.in);
          try(Database db =new Database() ){
		System.out.println("\033[H\033[2J");
		bOpen();
		printn(LocalDate.now());
		print("Title: ");
		bClose();

		String title = sc.nextLine().strip();
		while(title.length()==0){
			System.out.println("Invalid title. Provide a valid title");
			title = sc.nextLine().strip();
		}

		bOpen();
		System.out.print("Text:");

		bClose();

		String txt = sc.nextLine();

		Note newone = new Note(title,txt);
		newone.setuid(crd.getId());
		

		int result = db.addNote(newone);
		db.close();}
		
		catch(Exception e){
			System.out.println("failed to insert a note" +e);
			sc.nextLine();
		}
		finally{}
	

	}
	public static void deleteNote(Credential crd){
		clr();

	//	print("this feature is in progress :-)");
		Scanner sc = new Scanner(System.in);
	//	sc.nextLine();

		try(Database db  = new Database();)
		{	PreparedStatement stmt = db.conn.prepareStatement("select id,title,body, last_change from notes where user_id = ? order by last_change asc, id asc ");
			stmt.setInt(1,crd.getId());

			ResultSet output = stmt.executeQuery();

			List<Note> noteList = new ArrayList<>();
			bOpen();
			String str1 = String.format("%-10.10s","S.No");
			str1 += String.format("%-30.30s","Title");
			str1 += " "+String.format("%-20.20s", "Date");
			str1 +=" "+String.format("%-60.60s", "Text");
			printn(str1);

			while(output.next()){
				String text = output.getString("body");
				String title = output.getString("title");
				LocalDate date = output.getObject("last_change", LocalDate.class);
				int uid = crd.getId();
				int nid = output.getInt("id");
				Note temp = new Note(title, text);
				temp.setDate(date);
				temp.setuid(uid);
				temp.setnid(nid);
				noteList.add(temp);
				int siz = noteList.size();

				printn("");
				str1 = String.format("%-10.10s","["+siz+"]");
				str1 += String.format("%-30.30s",temp.getTitle());
				str1 += " "+String.format("%-20.20s", temp.getDate());
				str1 +=" " +String.format("%-60.60s", temp.getBody());
				print(str1);


			}

			bClose();
			printn("\n");
			if(noteList.size()==0){
				System.out.println("No notes added to delete");
				sc.nextLine();
				return;
			}
			print("Choose the note to delete:(default none)");
			int data = sc.nextInt();
			sc.nextLine();

			if((data>0)&&(data<=noteList.size())){
				Note temp1 = noteList.get(data-1);
				char answer = temp1.delShow();
				if(answer=='y'){
					int nid = temp1.getnid();
					stmt = db.conn.prepareStatement("delete from notes where id =?");
					stmt.setInt(1,temp1.getnid());
					stmt.executeUpdate();
					bOpen();
					print("Note deleted succesfully");
					sc.nextLine();

					bClose();

				}



			}
			





		}
		catch(Exception e){
			System.out.print("Note could not be deleted");
		}

		


	}
	public static void editNote(Credential crd){
		clr();


		Scanner sc = new Scanner(System.in);


		try(Database db = new Database()){
			PreparedStatement stmt = db.conn.prepareStatement("select * from notes where user_id =?");
			stmt.setInt(1,crd.getId());
			ResultSet strOutput = stmt.executeQuery();
			List<Note> output = new ArrayList<>();
			clr();
			bOpen();
			String str1 = String.format("%-10.10s","S.No");
			str1 += String.format("%-30.30s","Title");
			str1 += " "+String.format("%-20.20s", "Date");
			str1 +=" "+String.format("%-60.60s", "Text");
			printn(str1);
			while(strOutput.next()){
				Note temp = new Note(strOutput.getString("title"), strOutput.getString("body"));
				temp.setDate(strOutput.getObject("last_change", LocalDate.class));
				temp.setnid(strOutput.getInt("id"));
				output.add(temp);
				int size = output.size();
				printn("");	
				  str1 = String.format("%-10.10s","["+size+"]" );
				str1 += String.format("%-30.30s",temp.getTitle());
				str1 += " "+String.format("%-20.20s", temp.getDate());
				str1 += " "+String.format("%-60.60s",temp.getBody());
				print(str1);
			}
			if(output.size()==0){
				System.out.println("No notes added to edit");
				sc.nextLine();
				return;
			}
			printn("\n\n");
			bClose();
			print("Choose the note to edit.(Default is none)");
			String ansEdit = sc.nextLine();
			
			try{
				int ans = Integer.parseInt(ansEdit);
				if((ans>0)&&(ans<=output.size())){
				Note temp2 = output.get(ans-1);
		         	boolean result =temp2.editIt();
				
				stmt =  db.conn.prepareStatement("update notes  set body=?, last_change =? where id= ?");
				stmt.setString(1,temp2.getBody());
				stmt.setObject(2, LocalDate.now());
				stmt.setInt(3,temp2.getnid());
				if(result){

				int ans1 = stmt.executeUpdate();
				bOpen();
				print("Note edited Successfully");
				bClose();
				sc.nextLine();}


				
				
				


				}

			}catch(SQLException e){
				print("Could not edit note:-(");
				sc.nextLine();
			}catch(Exception e){}

			




			
			
		}catch(Exception e){
			print("Could not edit notes "+e);
			sc.nextLine();

		}




	}

	public static void viewNote(Credential crd){

		Scanner sc= new Scanner(System.in);
	 try(Database db = new Database()){
		
		PreparedStatement stmt = db.conn.prepareStatement("select id, user_id,title, body , last_change from notes where user_id=? order by last_change asc, id asc");
		stmt.setInt(1,crd.getId());
		ResultSet execSet = stmt.executeQuery();
		List<Note> output = new ArrayList<>();

		clr();
		bOpen();
			String str1 = String.format("%-10.10s","S.No");
			str1 += String.format("%-30.30s","Title");
			str1 += " "+String.format("%-20.20s", "Date");
			str1 +=" "+String.format("%-60.60s", "Text");
			printn(str1);
		while(execSet.next()){

			Note temp = new Note(execSet.getString("title"), execSet.getString("body"));
			temp.setuid(execSet.getInt("user_id"));
			temp.setDate(execSet.getObject("last_change",LocalDate.class));
			temp.setnid(execSet.getInt("id"));

			output.add(temp);
			int siz = output.size();
			printn("");
			str1 = String.format("%-10.10s","["+siz+"]");
			str1 += String.format("%-30.30s",temp.getTitle());
			str1 += " "+String.format("%-20.20s", temp.getDate());
			str1 +=" " +String.format("%-60.60s", temp.getBody());
			printn(str1);
			printn("");

		}
		print("\033[0m");

		if(output.size()==0){
			System.out.println("No notes added to view");
			sc.nextLine();


		}else{
		System.out.print("Choose the note to view.Default is first: ");
			String siz = sc.nextLine();


			if(0<siz.length() ){
				try{
					int noteNum = Integer.parseInt(siz);
					if((0<noteNum)&&(noteNum<=output.size())){
						Note ans =output.get(noteNum-1);
						ans.show();
					}
				}catch( NumberFormatException e){
					Note ans = output.get(0);
					ans.show();

				}

				


			}else{
				Note ans = output.get(0);
				ans.show();
			}
		}		

		db.close();}
	 	catch(Exception e){
			System.out.println("unable to view your notes :-( " +e);
		       sc.nextLine();	
		}


	}



}
