package ra.com.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.com.models.entity.Order;
@Repository
@Transactional
public interface IOrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findAllById( Pageable pageable);
}
