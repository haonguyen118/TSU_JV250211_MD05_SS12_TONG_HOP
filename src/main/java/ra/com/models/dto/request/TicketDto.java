package ra.com.models.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TicketDto {
    @NotBlank(message = "Tên vé không được để trống")
    private String ticketName;
    @NotNull(message = "Giá vé không được để trống")
    private Double price;
    @NotBlank(message = "Mô tả không được để trống")
    private String description;
}
