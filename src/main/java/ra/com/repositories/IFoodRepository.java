package ra.com.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.com.models.dto.response.FoodDataResponse;
import ra.com.models.entity.Food;

import java.util.List;

@Repository
@Transactional
public interface IFoodRepository extends JpaRepository<Food, Long> {
    Page<Food> findAllByFoodNameContainingIgnoreCase(String searchName, Pageable pageable);

    Food findFoodByFoodName(String foodName);

    Food getFoodByFoodNameAndIdNot(String foodName, Long id);


    void deleteFoodById(Long id);


}



