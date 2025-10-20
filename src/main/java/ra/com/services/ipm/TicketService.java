package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.com.models.dto.request.TicketDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.dto.response.TicketDataResponse;
import ra.com.models.entity.Ticket;
import ra.com.repositories.ITicketRepository;
import ra.com.services.ITicketService;
@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService implements ITicketService {

    private final ITicketRepository ticketRepository;
    @Override
    public Page<TicketDataResponse> getAllTicketByTicketName(String search, Pageable pageable) {
        return ticketRepository.getAllByTicketNameContains(search, pageable).map(TicketDataResponse::new);

    }

    @Override
    public DataResponse addTicket(TicketDto ticketDto) {
        Ticket ticket = ticketRepository.findByTicketName(ticketDto.getTicketName());
        if (ticket != null) {
            log.error("Ticket already exists");
            throw new IllegalStateException("Ticket already exists");
        }
        ticket = new Ticket();
        ticket.setTicketName(ticketDto.getTicketName());
        ticket.setPrice(ticketDto.getPrice());
        ticket.setDescription(ticketDto.getDescription());
        ticketRepository.save(ticket);
        return new DataResponse(201, "Ticket added successfully");
    }

    @Override
    public Ticket updateTicket(TicketDto ticketDto, Long id) {
        Ticket ticket = ticketRepository.findByTicketNameAndIdNot(ticketDto.getTicketName(), id);
        if (ticket != null) {
            log.error("Ticket already exists");
            throw new IllegalStateException("Ticket already exists");
        }
        ticket = ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("Ticket id not found"));
        ticket.setTicketName(ticketDto.getTicketName());
        ticket.setPrice(ticketDto.getPrice());
        ticket.setDescription(ticketDto.getDescription());
        ticketRepository.save(ticket);
        return ticket;
    }

    @Override
    public Ticket findTicketById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("Ticket id not found"));
    }

    @Override
    public void deleteTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id).orElse(null);
        if(ticket != null) {
            ticketRepository.delete(ticket);
        }else {
            log.error("Ticket id not found");
            throw new IllegalStateException("Ticket id not found");
        }
    }
}
