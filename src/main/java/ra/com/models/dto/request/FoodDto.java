package ra.com.models.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class FoodDto {
    @NotBlank(message = "Tên thực phẩm không được để trống")
    private String foodName;
    @NotNull(message = "Giá không được bỏ trống")
    private Double price;
    @NotBlank(message = "Mô tả không được để trống")
    private String description;
}
