package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.com.repositories.IOrderTicketDetailRepository;
import ra.com.services.IOrderTicketDetailService;
@Service
@RequiredArgsConstructor
public class OrderTicketDetailService implements IOrderTicketDetailService {

    private final IOrderTicketDetailRepository orderTicketDetailRepository;
}
