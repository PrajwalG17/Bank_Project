package bankApp;

import java.util.Iterator;
import java.util.List;

import bankDAO.TransactionDAOImpl;
import bankDAO.TransactionDao;
import bankDTO.Customer;
import bankDTO.Transaction;

public class Passbook {
	public static void getPassbook(Customer c) {
		TransactionDao tdao=new TransactionDAOImpl();
		List<Transaction>
		passbook=tdao.getTransaction(c.getAccno());
		Iterator<Transaction> it=passbook.iterator();
		while(it.hasNext()) {
			Transaction t=it.next();
			System.out.println("<------------------------------------->");
			System.out.println("Transaction Id :"+t.getTransactionId());
			System.out.println("Account_number:"+t.getRec_acc());
			System.out.println("Transaction type:"+t.getTransaction());
			System.out.println("Transaction Date:"+t.getDate());
			if(t.getTransaction().equals("CREDITED")) {
				System.out.println("+"+t.getAmount());
	         System.out.println("Current Balane:"+t.getBalance());
	         System.out.println("<------------------------------------->");
			}
	         else {
	        	 System.out.println("-"+t.getAmount());
	        	 System.out.println("Current Balance:"+t.getBalance());
	        	 System.out.println("<----------------------------------->");
	         }
			}
		}
}
