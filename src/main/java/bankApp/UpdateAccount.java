package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDTO.Customer;

public class UpdateAccount {
	public static void updateAccount(Customer c) {
		Scanner sc=new Scanner(System.in);
		CustomerDao cdao=new CustomerDAOImpl();
		int choice =0;
		System.out.println("Enter your field to be Updated");
		do {
			System.out.println("1.Name");
			System.out.println("2.PhoneNumber");
			System.out.println("3.EmailId");
			choice=sc.nextInt();
			switch(choice) {
			case 1:{
				System.out.println("Enter a new name");
				c.setName(sc.next());
			boolean res=cdao.updateCustomer(c);
			if(res) {
				System.out.println("Name updated to "+c.getName()+"Succesfully");
			}
				else {
					System.out.println("failed to update name!");
				}
			break;
			}
			case 2:{
				System.out.println("Enter the phonenumber to be updated");
			c.setPhone(sc.nextLong());
			boolean res=cdao.updateCustomer(c);
			if(res) {
				System.out.println("PhoneNumber updated to "+c.getPhone()+"Successfully.");
			}
			else {
				System.out.println("Failed to update phone number!");
			}
			break;
			}
			case 3:{
				System.out.println("Enter the mailId to be Updated");
				c.setMail(sc.next());
				boolean res=cdao.updateCustomer(c);
				if(res) {
					System.out.println("mail id updated to "+c.getMail()+"Succesfully.");
				}
				else {
					System.out.println("Failed to update!");
				}
				break;
			}
			case 4:
				System.out.println("Exist to main menu");
			break;
			default:
				System.out.println("Invalid choice! Enter the currect Choice");
			}
		}while(choice!=4);
	}
}
