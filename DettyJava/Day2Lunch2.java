import java.util.Scanner;
public class Day2Lunch2 {

public static void main(String[] args){

int initialBalance = 1000;

Scanner input = new Scanner(System.in);
	while (true){
System.out.println("\n ATM SIMULATION MENU");
System.out.println("Enter 1 -----> Deposit");
System.out.println("Enter 2 ---->  Withdraw");
System.out.println("Enter 3 ---->  Balance");
System.out.println("Enter 4 ---->  Exist");
System.out.print("\n Choose a Option: ");
int Userinput = input.nextInt(); 

 switch (Userinput) {

                case 1:
                    System.out.print("Enter Amount to Deposit: ");
                     int amountDeposited = input.nextInt();
                    initialBalance = initialBalance + amountDeposited;
                    System.out.print("Amount Added Successfully");
                    break;
                   
        	 case 2:
        		System.out.print("Enter Amount you want to Withdraw: ");
        		int amountWithdraw = input.nextInt();
        		
        		if (initialBalance >= amountWithdraw){
        		
        			initialBalance = initialBalance - amountWithdraw;
        			System.out.println("Amount withdraw Successfully");
        		
        		}
        		else {
        		
        		System.out.println("Insufficient Ballance");
        		}
        		
        		      break;
        		
        	case 3:
        	
        		System.out.println("Enter 3 To Check Available Balance: ");
        		int checkBalance = input.nextInt();
        		System.out.println("your Balance is: " + initialBalance);
      
                    break;
              		      
        	case 4:
        	
        		return;
        
        	default:
        	
        	System.out.println("Enter a Valid Number");
        	
        		
	  		


}

}
}
}

