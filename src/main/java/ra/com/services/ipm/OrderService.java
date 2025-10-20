package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ra.com.models.dto.request.OrderDto;
import ra.com.models.dto.response.OrderDataResponse;
import ra.com.models.dto.response.ResponseWrapper;
import ra.com.models.entity.*;
import ra.com.repositories.IOrderFoodDetailRepository;
import ra.com.repositories.IOrderRepository;
import ra.com.repositories.IOrderTicketDetailRepository;
import ra.com.services.IOrderService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {

    private final IOrderFoodDetailRepository orderFoodDetailRepository;

    private final IOrderTicketDetailRepository orderTicketDetailRepository;

    private final IOrderRepository orderRepository;

    private final FoodService foodService;

    private final TicketService ticketService;

    @Override
    public Page<Order> findAll( Pageable pageable) {
        return orderRepository.findAllById(pageable);
    }

    @Override
    public ResponseEntity<?> create(OrderDto orderDto, Account account) {
        double totalPriceFood = 0;
        double totalPriceTicket = 0;
        for (Map.Entry<Long, Integer> entry : orderDto.getFoodIds().entrySet()) {
            Food food = foodService.findById(entry.getKey());
            totalPriceFood += food.getPrice();
        }
        for (Map.Entry<Long, Integer> entry : orderDto.getTicketIds().entrySet()) {
            Ticket ticket = ticketService.findTicketById(entry.getKey());
            totalPriceTicket += ticket.getPrice();
        }
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setSalesAgent(account);
        order.setTotalAmount(totalPriceFood + totalPriceTicket);
        try {
            Order newOrder = orderRepository.save(order);
            for(Map.Entry<Long, Integer> entry : orderDto.getFoodIds().entrySet()) {
                Food food = foodService.findById(entry.getKey());
                OrderFoodDetail orderFoodDetail = new OrderFoodDetail();
                orderFoodDetail.setFood(food);
                orderFoodDetail.setOrder(newOrder);
                orderFoodDetail.setQuantity(entry.getValue());
                orderFoodDetail.setPriceBuy(food.getPrice());
                orderFoodDetailRepository.save(orderFoodDetail);
            }
            for(Map.Entry<Long, Integer> entry : orderDto.getTicketIds().entrySet()) {
                Ticket ticket = ticketService.findTicketById(entry.getKey());
                OrderTicketDetail orderTicketDetail = new OrderTicketDetail();
                orderTicketDetail.setTicket(ticket);
                orderTicketDetail.setOrder(newOrder);
                orderTicketDetail.setQuantity(entry.getValue());
                orderTicketDetail.setPriceBuy(ticket.getPrice());
                orderTicketDetailRepository.save(orderTicketDetail);
            }
            log.info("Tạo đơn hàng thành công");
            return ResponseEntity.ok().body(
                    ResponseWrapper.builder()
                            .code(201)
                            .httpStatus(HttpStatus.CREATED)
                            .data(newOrder)
                            .build()
            );
        }catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseWrapper.builder()
                            .code(400)
                            .httpStatus(HttpStatus.BAD_REQUEST)
                            .data("Tạo đơn hàng thất bại")
                            .build()
            );
        }
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public ResponseEntity<?> findOrderById(Long id) {
        Order order = findById(id);
        if(order != null) {
            OrderDataResponse orderResponse = new OrderDataResponse();
            orderResponse.setId(order.getId());
            orderResponse.setSalesAgent(order.getSalesAgent().getFullName());
            orderResponse.setTotalAmount(order.getTotalAmount());
            orderResponse.setOrderDate(order.getOrderDate());
            List<OrderFoodDetail> orderFoodDetails = orderFoodDetailRepository.findAllByOrder_Id(id);
            List<OrderTicketDetail> orderTicketDetails = orderTicketDetailRepository.findAllByOrder_Id(id);
            Map<String, Integer> foods = orderFoodDetails.stream().collect(Collectors.toMap(ofd -> ofd.getFood().getFoodName(), OrderFoodDetail::getQuantity));
            Map<String, Integer> tickets = orderTicketDetails.stream().collect(Collectors.toMap(otd -> otd.getTicket().getTicketName(), OrderTicketDetail::getQuantity));
            orderResponse.setFoods(foods);
            orderResponse.setTickets(tickets);
            return ResponseEntity.ok().body(
                    ResponseWrapper.builder()
                            .code(200)
                            .httpStatus(HttpStatus.OK)
                            .data(orderResponse)
                            .build()
            );
        }else {
            return ResponseEntity.badRequest().body(
                    ResponseWrapper.builder()
                            .code(404)
                            .httpStatus(HttpStatus.BAD_REQUEST)
                            .data("Id không tồn tại")
                            .build()
            );
        }
    }
}
