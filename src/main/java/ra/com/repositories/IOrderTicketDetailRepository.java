package ra.com.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.com.models.entity.OrderTicketDetail;

import java.util.List;

@Transactional
@Repository
public interface IOrderTicketDetailRepository extends JpaRepository<OrderTicketDetail, Long> {
    List<OrderTicketDetail> findAllByOrder_Id(Long orderId);
}
