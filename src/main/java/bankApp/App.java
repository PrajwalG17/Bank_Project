package bankApp;

import java.util.Scanner;

import bankDTO.Customer;

public class App {
	public static void options(Customer c) {
		Scanner sc=new Scanner(System.in);
		int choice=0;
		System.out.println("Welcome "+c.getName()+" ");
		System.out.println("Enter your choice ");
		do {
			System.out.println("1.Check Balance");
			System.out.println("2.Deposit");
			System.out.println("3.Transfer the Amount");
			System.out.println("4.Passbook");
			System.out.println("5.Update Your Account");
			System.out.println("6.Reset Pin");
			System.out.println("7.Go Back To Main Menu");
			 choice=sc.nextInt();
			switch(choice) {
			case 1:{
				System.out.println("Your balance is Rs."+c.getBal());
				break;
			}
		   case 2:
		             	Deposit.deposit(c);
			break;
		
			
			case 3:
		               TransferAmount.transferAmount(c);
			break;

			case 4:
			           Passbook.getPassbook(c);
			break;

			
			case 5:
		          	UpdateAccount.updateAccount(c);
		    break; 
			
			
			case 6:
		          	ResetPin.resetPin(c);
			break;
			
			
			case 7:
				   System.out.println("Entering to th main menu");
			break;
			
			
			default:System.out.println("Invalid choice.Enterd the currect choice!");
			}
		}while(choice!=7);
		}
}
