package ra.com.models.entity;

import jakarta.persistence.*;
import lombok.*;
import ra.com.models.dto.constants.ROLE;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String username;
    private String password;
    private String phone;
    private String fullName;
    @Enumerated(EnumType.STRING)
    private ROLE role;
}
