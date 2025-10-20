package ra.com.models.dto.response;

import lombok.*;
import ra.com.models.dto.constants.ROLE;

import javax.management.relation.Role;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AccountResponseDto {
    private String username;
    private String fullName;
    private String type = "Bearer";
    private String token;
    private ROLE role;
}
