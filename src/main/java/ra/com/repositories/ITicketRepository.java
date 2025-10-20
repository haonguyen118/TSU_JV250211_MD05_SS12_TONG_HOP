package ra.com.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.models.entity.Ticket;

import java.util.List;

public interface ITicketRepository extends JpaRepository<Ticket,Long> {
    Page<Ticket> getAllByTicketNameContains(String search, Pageable pageable);

    Ticket findByTicketName(String ticketName);

    Ticket findByTicketNameAndIdNot(String ticketName, Long ticketId);


    List<Ticket> id(Long id);
}
