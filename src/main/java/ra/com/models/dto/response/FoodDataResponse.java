package ra.com.models.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.com.models.entity.Food;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class FoodDataResponse {
    private String foodName;
    private Double price;

    public FoodDataResponse(Food food) {
        this.foodName = food.getFoodName();
        this.price = food.getPrice();
    }
}
