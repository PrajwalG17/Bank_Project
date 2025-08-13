package bankApp;

import java.util.Scanner;

import bankDAO.CustomerDAOImpl;
import bankDAO.CustomerDao;
import bankDAO.TransactionDAOImpl;
import bankDAO.TransactionDao;
import bankDTO.Customer;
import bankDTO.Transaction;
import bankDTO.TransactionId;

public class TransferAmount {
	public static void transferAmount(Customer c) {//c->sender account which you logged in
		CustomerDao cdao=new CustomerDAOImpl();
		TransactionDao tdao=new TransactionDAOImpl();
		Transaction t1=null;
		Transaction t2=null;
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the amount to be transfered");
		double amount=sc.nextDouble();
		System.out.println("enter the benificiary account number");
		long recever_accno=sc.nextLong();//receiver-> receiver data
		Customer receiver=cdao.getCustomer(recever_accno);
		if(c.getAccno()!=receiver.getAccno()&&c.getBal()>0&&c.getBal()>=amount&&amount>0) {
			System.out.println("enter your pin");
			int pin=sc.nextInt();
			if(pin==c.getPin()) {
				c.setBal(c.getBal()-amount);
				boolean c_res=cdao.updateCustomer(c);
				if(c_res) {
					t1=new Transaction();
					t1.setTransactionId(TransactionId.generateTransactionId());
					t1.setUseracc(c.getAccno());
					t1.setRec_acc(receiver.getAccno());
					t1.setTransaction("DEBITED");
					t1.setAmount(amount);
					t1.setBalance(c.getBal());
					boolean res1=tdao.insertTransaction(t1);
				}
				
				
	//AMOUNT IS GETTING DEBITED FROM SENDER ACCOUNT//
				
				receiver.setBal(receiver.getBal()+amount);
				boolean receiver_res=cdao.updateCustomer(receiver);
				if(receiver_res) {
					{
						t2=new Transaction();
						t2.setTransactionId(t1.getTransactionId());
						t2.setUseracc(receiver.getAccno());
						t2.setRec_acc(c.getAccno());
						t2.setTransaction("CREDITED");
						t2.setAmount(amount);
						t2.setBalance(receiver.getBal());
						boolean res1=tdao.insertTransaction(t2);
					}
				}
				
	// AMOUNT IS GETTING CREDITED TO RECEIVER ACCOUNT
				if(c_res&&receiver_res) {
					System.out.println("Transaction Succesfull");
					
				}
				else {
					System.out.println("Transaction failed!");
				}
			}
		}
		
	}
}
