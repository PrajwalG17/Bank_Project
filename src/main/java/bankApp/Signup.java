package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDTO.Customer;

public class Signup {
	public static void signup() {
		 Customer c=new Customer();
		 CustomerDao cdao=new CustomerDAOImpl();
		 Scanner sc=new Scanner(System.in);
		 System.out.println("<======Application form======>");
		 System.out.println("Enter your name:");
		 c.setName(sc.next());
		 System.out.println("Enter your phone:");  
		 c.setPhone(sc.nextLong());
		 System.out.println("Enter your mailId:");
		 c.setMail(sc.next());
		 System.out.println("Set a Pin:");
		 int pin=sc.nextInt();
		 System.out.println("Confirm the Pin:");
		 int confirm=sc.nextInt();
		 if(pin==confirm) {
			 c.setPin(pin); 
		boolean res=cdao.insertCustomer(c);
		if(res==true) {
			System.out.println("Data added succesfully.");
			c=cdao.getCustomer(c.getPhone(),c.getMail());
			System.out.println("Your account Number is "+c.getAccno());
		}
		else {
			System.out.println("Failed to create a account");
		        }
		    }
	    }
}
