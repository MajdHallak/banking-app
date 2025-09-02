package bryte.web.app.IOBank.repository;

import bryte.web.app.IOBank.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, String> {

}