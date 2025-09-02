package bryte.web.app.IOBank.repository;

import bryte.web.app.IOBank.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

}