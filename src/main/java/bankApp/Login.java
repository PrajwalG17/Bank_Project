package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDTO.Customer;

public class Login {
	public static void login() {
		Scanner sc=new Scanner(System.in);
		CustomerDao cdao=new CustomerDAOImpl();
		System.out.println("enter your account number :");
		long accno=sc.nextLong();
		System.out.println("enter your pin:");
		int pin=sc.nextInt();
		Customer c=cdao.getCustomer(accno, pin);
		if(c!=null) {
			if(c.getAccno()==1100110011) {
				System.out.println("welcome admin "+c.getName());
				Admin.admin(c);
			}
			else {
			System.out.println("Login succesfull!");
		 App.options(c);
		}
		}
		else {
			System.out.println("Failed to login!");
		}
		}
}
