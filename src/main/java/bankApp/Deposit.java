package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDAO.TransactionDAOImpl;
import bankDAO.TransactionDao;
import bankDTO.Customer;
import bankDTO.Transaction;
import bankDTO.TransactionId;

public class Deposit {
	public static void deposit(Customer c) {
		CustomerDao cdao=new CustomerDAOImpl();
		TransactionDao tdao=new TransactionDAOImpl();
		Scanner sc=new Scanner(System.in);
			System.out.println("Enter the amount to be deposited");
			double amount=sc.nextDouble();
		c.setBal(c.getBal()+amount);
		boolean res=cdao.updateCustomer(c);
		if(res) {
			Transaction t=new Transaction();
			t.setTransactionId(TransactionId.generateTransactionId());
			t.setUseracc(c.getAccno());
			t.setRec_acc(c.getAccno());
			t.setTransaction("CREDITED");
			t.setAmount(amount);
			t.setBalance(c.getBal());
			boolean res1=tdao.insertTransaction(t);
			if(res) {
				System.out.println("Amount of Rs. "+amount+"has been added successfully!");
				System.out.println("you were updated balance is "+c.getBal());
			}
			else {
				System.out.println("Failed to deposite! try again later");
			     }
		      }
			}	
}
