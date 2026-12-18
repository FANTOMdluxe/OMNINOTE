package take1;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
import java.util.Scanner;



class Template{


	public static void goodbye(Credential crd){
		System.out.print("\033[H\033[2J");
		System.out.print("Goodbye. Your notes are saved :-)");
		try{
		TimeUnit.SECONDS.sleep(1);}
		catch(Exception e){
			Scanner sc = new Scanner(System.in);
			sc.nextLine();
		}



	}
	public static void template1(Credential crd){
	 String lineEqual = "=".repeat(120);
	 System.out.println("\033[H\033[2J");



	 String name  ="""
========================================================================================================================
	 		          a diary that remembers — but doesn't talk back
========================================================================================================================
                                 ___  __  __ _   _ ___   _   _  ___ _____ _____
                                / _ \\|  \\/  | \\ | |_ _| | \\ | |/ _ \\_   _| ____|
                               | | | | |\\/| |  \\| || |  |  \\| | | | || | |  _|
                               | |_| | |  | | |\\  || |  | |\\  | |_| || | | |___
                                \\___/|_|  |_|_| \\_|___| |_| \\_|\\___/ |_| |_____|
========================================================================================================================
"""; 
	 String name2 = "OMNI NOTE";
	 String version = "v1.0";
       	 LocalDate listDate ;
	 String totalString = name2+" ".repeat(1) + version+" ".repeat(30) + "User: "+crd.getUser()+"  ".repeat(20)+"Date:"+LocalDate.now();
	 System.out.println(name);
	 System.out.println(lineEqual);
	 System.out.println(totalString);
	 System.out.println(lineEqual);



		
	}
}
