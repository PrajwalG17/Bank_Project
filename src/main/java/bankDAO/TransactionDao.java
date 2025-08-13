package bankDAO;

import java.util.List;

import bankDTO.Transaction;

public interface TransactionDao {
	public boolean insertTransaction(Transaction t);
	public List getTransaction(long user);
	public List getTransaction();
}
