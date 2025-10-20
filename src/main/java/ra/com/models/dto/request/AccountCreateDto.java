package ra.com.models.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AccountCreateDto {
    @NotBlank(message = "username not null")
    private String username;
    @NotBlank(message = "password not null")
    @Size(min = 8,message = "password is not valid (min 8 character)")
    private String password;
    @NotBlank(message = "phone number not null")
    @Pattern(regexp = "^(03|05|07|08|09)\\d{8}$")
    private String phone;
    @NotBlank(message = "fullName not null")
    private String fullName;
}
