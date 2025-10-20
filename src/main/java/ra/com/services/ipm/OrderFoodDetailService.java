package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.com.repositories.IOrderFoodDetailRepository;
import ra.com.services.IOrderFoodDetailService;
@Service
@RequiredArgsConstructor
public class OrderFoodDetailService implements IOrderFoodDetailService {

    private final IOrderFoodDetailRepository orderFoodDetailRepository;
}
