package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.models.entity.Account;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<Account,Long> {
    boolean existsByUsername(String username);

    Optional<Account> findByUsername(String username);

}
