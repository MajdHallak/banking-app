package bryte.web.app.IOBank.repository;

import bryte.web.app.IOBank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {

}