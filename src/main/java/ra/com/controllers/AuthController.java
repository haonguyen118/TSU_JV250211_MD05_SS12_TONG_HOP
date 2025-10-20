package ra.com.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.method.P;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.com.models.dto.constants.ROLE;
import ra.com.models.dto.request.AccountCreateDto;
import ra.com.models.dto.request.LoginRequestDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.dto.response.ResponseWrapper;
import ra.com.services.ipm.AccountService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AccountService accountService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AccountCreateDto accountCreateDto) {
        DataResponse dataResponse = accountService.register(accountCreateDto);
        return new ResponseEntity<>(dataResponse, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login( @RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .httpStatus(HttpStatus.OK)
                        .code(HttpStatus.OK.value())
                        .data(accountService.login(loginRequestDto))
                        .build()
        );
    }
}
