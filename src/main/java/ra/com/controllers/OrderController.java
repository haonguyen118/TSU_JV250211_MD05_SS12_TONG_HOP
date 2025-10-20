package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import ra.com.models.dto.request.OrderDto;
import ra.com.models.dto.response.ResponseWrapper;
import ra.com.security.UserPrinciple;
import ra.com.services.IOrderService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final IOrderService orderService;

    @GetMapping(produces = "application/json")
    public ResponseEntity<?> findAll(@PageableDefault(size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok().body(orderService.findAll(pageable));
    }

        @PostMapping
        public ResponseEntity<?> save (@RequestBody OrderDto orderDto, @AuthenticationPrincipal UserPrinciple
        userPrinciple){
            return orderService.create(orderDto, userPrinciple.getAccount());
        }

        @GetMapping("/{id}")
        public ResponseEntity<?> findById (@PathVariable Long id){
            return orderService.findOrderById(id);
        }
    }
