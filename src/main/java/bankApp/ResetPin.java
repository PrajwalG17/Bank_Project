package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDTO.Customer;

public class ResetPin {
	public static void resetPin(Customer c) {
		Scanner sc=new Scanner(System.in);
		CustomerDao cdao=new CustomerDAOImpl();
		System.out.println("Enter your PhoneNumber");
		long phone=sc.nextLong();
		System.out.println("Enter your mailId");
	  String mail=sc.next();
			 if(phone==c.getPhone()&&mail.equals(c.getMail())){
				 System.out.println("Enter a New Pin");
				 int pin=sc.nextInt();
				 System.out.println("Confirm Pin");
				 int confirm=sc.nextInt();
				 if(pin==confirm) {
					 c.setPin(pin);
					 boolean res=cdao.updateCustomer(c);
					 if(res) {
						 System.out.println("Pin Updated to "+c.getPin()+" Successfully.");
					 }
					 else {
						 System.out.println("Failed to update Pin!");
					 }
				 }
				 else {
					 System.out.println("Pin mismatch or incorrect Pin");
				 }
			 }
			 else {
				 System.out.println("Incorrect Phone number or mailId");
			 }
	}
}
