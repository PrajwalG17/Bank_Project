package bankApp;

import java.util.List;
import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDTO.Customer;

public class Welcome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice=0;
		System.out.println("<=======Welcome To SBI Bank=======>");

		do   {
			System.out.println("1.Customer Login");
			System.out.println("2.create a account");
			System.out.println("3.exist");
			 choice=sc.nextInt();
			 switch(choice){
				 case 1:{
					Login.login();
					break;
				 }
			 case 2:{
				 Signup.signup();
				 break;
			 }
			 case 3:{
				 System.out.println("Existing the Application. Thank You");
				 break;
			 }
			 case 4:{
				 CustomerDao cdao=new CustomerDAOImpl();
				 List<Customer> Lc=cdao.getCustomer();
				 for(Customer c:Lc) {
					 System.out.println(c);
				 }
				 }
					default:
						System.out.println("Invalid input.please try again!");
			 }
		}while(choice!=3);
	}
}
