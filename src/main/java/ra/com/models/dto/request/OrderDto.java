package ra.com.models.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
;
import java.util.Map;
@NoArgsConstructor
@Data
@Builder
@AllArgsConstructor
public class OrderDto {
    private Map<Long, Integer> foodIds;
    private Map<Long, Integer> ticketIds;
}
