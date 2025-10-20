package ra.com.models.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ResponseWrapper<T>{
    private HttpStatus httpStatus;
    private int code;
    private T data;
}
