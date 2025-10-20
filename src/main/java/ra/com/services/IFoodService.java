package ra.com.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.com.models.dto.request.FoodDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.dto.response.FoodDataResponse;
import ra.com.models.entity.Food;

import java.util.List;

public interface IFoodService {
    Page<FoodDataResponse> findAll(String searchName, Pageable pageable);

    DataResponse addFood(FoodDto foodDto);

    Food updateFood(FoodDto foodDto, Long id);

    void deleteFood(Long id);

    Food findById(Long id);
}
