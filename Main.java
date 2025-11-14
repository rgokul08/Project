import java.util.*;
class Main {
	public static void main (String args[]){
	Scanner sc=new Scanner (System.in);
	System.out.println("Welcome to Secure Access System");
	System.out.println("1.  Sign up");
	System.out.println("2. Login");	
	System.out.print("Enter the Choice : ");
	int choice =sc.nextInt();
	

	String savedUserName ="";
	String savedPassword ="";
	sc.nextLine();


	if (choice==1){
	System.out.println();
	System.out.println("Sign up");
	System.out.print("Enter the user name :");
	savedUserName=sc.nextLine();
	System.out.println();
	System.out.print("Enter the password :");
	savedPassword=sc.nextLine();
	System.out.println("Sign up Successful!! Now please login in");
	System.out.println();
	System.out.println("Login");
	System.out.print("Enter the user name :");
	String inputUserName =sc.nextLine();
	System.out.println();
	System.out.print("Enter the password :");	
	String inputPassword =sc.nextLine();
	if (inputUserName.equals(savedUserName) && inputPassword.equals(savedPassword)){
		System.out.println("Login Successful!! Welcome " + savedUserName+"!");
	}
	else{
		System.out.println("Login Failed!! Incorrect username or password.");
	}
}
	else if(choice ==2){
		System.out.println("Login");
		System.out.print("Enter the user name :");
		String inputUserName =sc.nextLine();
		System.out.println();
		System.out.print("Enter the password :");	
		String inputPassword =sc.nextLine();
		if (savedUserName.equals("")&& savedPassword.equals("")){
			System.out.println("No user found! Please sign up first.");
		}
		else if (inputUserName.equals(savedUserName) && inputPassword.equals(savedPassword)){
			System.out.println("Login Successful!! Welcome " + savedUserName+"!");
		}
		else{
			System.out.println("Login Failed!! Incorrect username or password.");
		}


	}
	else{
		System.out.println("Invalid Choice! Please select either 1 or 2.");
	}
  sc.close();
   

	}
}
