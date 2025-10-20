package ra.com.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import ra.com.models.dto.request.OrderDto;
import ra.com.models.entity.Account;
import ra.com.models.entity.Order;

public interface IOrderService {
    Page<Order> findAll( Pageable pageable);

    ResponseEntity<?>  create(OrderDto orderDto, Account account);

    Order findById(Long id);

    ResponseEntity<?> findOrderById(Long id);

}
