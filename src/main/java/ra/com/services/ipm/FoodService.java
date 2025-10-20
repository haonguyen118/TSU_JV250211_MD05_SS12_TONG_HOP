package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.com.models.dto.request.FoodDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.dto.response.FoodDataResponse;
import ra.com.models.entity.Food;
import ra.com.repositories.IFoodRepository;
import ra.com.services.IFoodService;

@Service
@RequiredArgsConstructor
public class FoodService implements IFoodService {

    private static final Logger log = LoggerFactory.getLogger(FoodService.class);
    private final IFoodRepository foodRepository;

    @Override
    public Page<FoodDataResponse> findAll(String searchName, Pageable pageable) {
        return foodRepository.findAllByFoodNameContainingIgnoreCase(searchName, pageable).map(e -> new FoodDataResponse(e));
    }

    @Override
    public DataResponse addFood(FoodDto foodDto) {
        Food food = foodRepository.findFoodByFoodName(foodDto.getFoodName());
        if (food != null) {
            log.error("Tên thực phẩm đã tồn tại");
            throw new IllegalArgumentException("Tên thực phẩm đã tồn tại");
        }
        Food newFood = new Food();
        newFood.setFoodName(foodDto.getFoodName());
        newFood.setPrice(foodDto.getPrice());
        newFood.setDescription(foodDto.getDescription());
        foodRepository.save(newFood);
        return new DataResponse(201, "Food added successfully");
    }

    @Override
    public Food updateFood(FoodDto foodDto, Long id) {
        Food food = foodRepository.getFoodByFoodNameAndIdNot(foodDto.getFoodName(), id);
        if (food != null) {
            log.error("Tên thực phẩm đã tồn tại");
            throw new IllegalArgumentException("Tên thực phẩm đã tồn tại");
        }
        food = foodRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        food.setId(id);
        food.setFoodName(foodDto.getFoodName());
        food.setPrice(foodDto.getPrice());
        food.setDescription(foodDto.getDescription());
        foodRepository.save(food);
        return food;
    }

    @Override
    public void deleteFood(Long id) {
        foodRepository.deleteFoodById(id);

    }

    @Override
    public Food findById(Long id) {
        return foodRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }
}
