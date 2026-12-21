package take1;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

class Credential{

	private String username;

	String getUser(){
		return this.username;
	}
	private void setUser(String data){
		this.username = data;
	}
	
	private String password;

	private void setPass(String data){
		this.password = data;
	}
	private String getPass(){
		return this.password;
	}
	


	private int id;

	private void setId(int data){
		this.id = data;
	}
	int getId(){
		return this.id;

	}



	//constructor
	public Credential( String username ,int id,String password){
		this.username = username;
		this.id = id;
		this.password = password;




	}
	public Credential(){
		
	}
	
	

	static Credential login(Database db) throws SQLException{

		System.out.print("\033[H\033[2J");


		Scanner sc  = new Scanner(System.in);
		System.out.println("welcome to Login Screen!!!");
		System.out.print("Enter Username: ");
		String uName = sc.nextLine().strip();
		System.out.print("Enter Password: ");
		String pWord= sc.nextLine().strip();

	       	int result= db.check(uName,pWord);
		Credential crd =new Credential();

		if(result!=-1){
			System.out.println("succesful login!!! with Id: " +result);
			crd.setId(result);
			crd.setUser(uName);
			crd.setPass(pWord);

		}else{

			System.out.println("login failed!!!");
		}
		return crd;		
	}



	static Credential register(Database db) throws SQLException{
		System.out.print("\033[H\033[2J");

		Scanner sc  = new Scanner(System.in);
		System.out.println("welcome to Register Screen!!!");

		System.out.print("Enter Username: ");
		String uName = sc.nextLine().strip();
		System.out.print("Enter Password: ");
		String pWord= sc.nextLine().strip();

	       	int result= db.add(uName,pWord);
		Credential crd =new Credential();

		if(result!=-1){
			System.out.println("succesful Registered!!! with Id: " +result);
			crd.setId(result);
			crd.setUser(uName);
			crd.setPass(pWord);
				
		}else{

			System.out.println("Registration failed!!!");
		}
		return crd;
		

	}
	static Credential start() throws SQLException {

		Database db = new Database();
		int identity = -1;

		System.out.print("\033[H\033[2J");
		Scanner sc = new Scanner(System.in);
		Credential crd = new Credential();
		while(crd.id==0){
			System.out.print("Login(L)/Register(R):");
			String data = sc.nextLine();
		//	if(data.length!=1){continue;}
			

			

			if(data.equals("L")){
				crd = login(db);

						}else if (data.equals("R")){
				crd = register(db);
			}else;			
		}
		db.close();
		return crd;
		

	}
	
	static String option2="""

		[1] View profile
		[2] Change Password
		[3] Menu
		[Q] Quit
		""";

	static void print(Object msg){
		System.out.print(msg);
	}
	static void printn(Object msg){
		print(msg + "\n");
	}
	static void bOpen(){
		print("\033[1m");
	}
	static void bClose(){
		print("\033[0m");
	}
	public String accountSetting(){
		Scanner sc = new Scanner(System.in);

	   while(true){
		Template.template1(this);	
		print(option2 + "\n\n");
		//print("=".repeat(150) + "\n");
		print("Choose an Option: ");
		String data = sc.nextLine();
		switch (data){
			case "1"->{
				this.profile();
			}
			case "2"->{
				this.changePassword();
			}
			case "3"->{return "";}
			case "Q"->{			
				return "EXIT";
			}
			default ->{}
		}
	   }
	  // return "";


		


	}
	public  void changePassword(){
		Template.template1(this);

		System.out.print("Old Password:");
		Scanner sc = new Scanner(System.in);
		String old = sc.nextLine();
		if(old.equals(this.getPass())){
			print("New password:");
			String navin = sc.nextLine();
			print("Retype new password:");
			String navin2 = sc.nextLine();
			if(navin.equals(navin2)){
				this.setPass(navin);
				this.changePword();
			}else{
				printn("Password change failed");
			        print("Login failed!!!");
				
				sc.nextLine();

			}

		}else{
			print("Login failed!!!");
			sc.nextLine();
		}

	}
	public  void  changePword(){
		Scanner sc = new Scanner(System.in);
		try(Database db = new Database()){
			PreparedStatement stmt = db.conn.prepareStatement("update credentials set password=? where id = ?");
			stmt.setString(1,this.getPass());
			stmt.setInt(2,this.getId());
			int outputInt =stmt.executeUpdate();
			System.out.println("password changed successfull:-)");
			sc.nextLine();


			
		}catch(Exception e){
			System.out.print("failed to update password "+e);
			sc.nextLine();
		}
	}

	public  void profile(){
		
	
		Template.template1(this);
		bOpen();
		printn("");
		printn("Username:"+this.username);
		printn("Password:"+this.password);
		printn("Id:"+this.id);
		bClose();
		Scanner sc = new Scanner(System.in);
		sc.nextLine();
	}
}
