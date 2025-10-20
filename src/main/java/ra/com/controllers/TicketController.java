package ra.com.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.com.models.dto.request.TicketDto;
import ra.com.models.dto.response.ResponseWrapper;
import ra.com.models.entity.Ticket;
import ra.com.services.ITicketService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tickets")
public class TicketController {
    private final ITicketService ticketService;

    @GetMapping
    public ResponseEntity<?> getAllTickets(@RequestParam(defaultValue = "") String search, @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .httpStatus(HttpStatus.OK)
                        .data(ticketService.getAllTicketByTicketName(search, pageable))
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> createTicket(@Valid @RequestBody TicketDto ticketDto) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(201)
                        .httpStatus(HttpStatus.CREATED)
                        .data(ticketService.addTicket(ticketDto))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTicket(@Valid @RequestBody TicketDto ticketDto, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .httpStatus(HttpStatus.OK)
                        .data(ticketService.updateTicket(ticketDto, id))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .httpStatus(HttpStatus.NO_CONTENT)
                        .data("Xóa thành công")
                        .build()
        );
    }
}
