package bankDTO;

import java.sql.Date;

public class Transaction {
	private long transactionId;
	private long useracc; 
	private long rec_acc;
	private Date date;
	private String transaction;
	private double amount;
	private double balance;
	public long getTransactionId() {
		return transactionId;
	}
	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", useracc=" + useracc + ", rec_acc=" + rec_acc
				+ ", date=" + date + ", transaction=" + transaction + ", amount=" + amount + ", balance=" + balance
				+ ", getTransactionId()=" + getTransactionId() + ", getUseracc()=" + getUseracc() + ", getRec_acc()="
				+ getRec_acc() + ", getDate()=" + getDate() + ", getTransaction()=" + getTransaction()
				+ ", getAmount()=" + getAmount() + ", getBalance()=" + getBalance() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}
	public long getUseracc() {
		return useracc;
	}
	public void setUseracc(long useracc) {
		this.useracc = useracc;
	}
	public long getRec_acc() {
		return rec_acc;
	}
	public void setRec_acc(long rec_acc) {
		this.rec_acc = rec_acc;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getTransaction() {
		return transaction;
	}
	public void setTransaction(String transaction) {
		this.transaction = transaction;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}


}
