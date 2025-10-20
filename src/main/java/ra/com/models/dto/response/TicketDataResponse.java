package ra.com.models.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.com.models.dto.request.TicketDto;
import ra.com.models.entity.Ticket;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TicketDataResponse {
    private String ticketName;
    private Double price;

    public TicketDataResponse(Ticket ticket) {
        this.ticketName = ticket.getTicketName();
        this.price = ticket.getPrice();
    }
}
