package ra.com.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.com.models.dto.request.TicketDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.dto.response.TicketDataResponse;
import ra.com.models.entity.Ticket;

public interface ITicketService {

    Page<TicketDataResponse> getAllTicketByTicketName (String search, Pageable pageable);

    DataResponse addTicket (TicketDto ticketDto);

    Ticket updateTicket (TicketDto ticketDto, Long id);

    void deleteTicket (Long ticketId);

    Ticket findTicketById(Long id);

}
