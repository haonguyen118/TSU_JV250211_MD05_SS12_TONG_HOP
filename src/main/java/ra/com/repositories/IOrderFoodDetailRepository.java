package ra.com.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.com.models.entity.OrderFoodDetail;

import java.util.List;

@Transactional
@Repository
public interface IOrderFoodDetailRepository extends JpaRepository<OrderFoodDetail, Long> {
    List<OrderFoodDetail> findAllByOrder_Id(Long orderId);
}
