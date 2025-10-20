package ra.com.models.dto.response;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import ra.com.models.entity.Account;

import java.time.LocalDateTime;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OrderDataResponse {
    private long id ;
    private String salesAgent ;
    private double totalAmount ;
    Map<String, Integer> foods ;
    Map<String, Integer> tickets ;
    private LocalDateTime orderDate ;
}
