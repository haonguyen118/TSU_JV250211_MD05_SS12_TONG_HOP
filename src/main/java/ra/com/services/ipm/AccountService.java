package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.server.ResponseStatusException;
import ra.com.models.dto.constants.ROLE;
import ra.com.models.dto.request.AccountCreateDto;
import ra.com.models.dto.request.LoginRequestDto;
import ra.com.models.dto.response.AccountResponseDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.entity.Account;
import ra.com.repositories.AuthRepository;
import ra.com.security.UserPrinciple;
import ra.com.security.jwt.JwtProvider;
import ra.com.services.IAccountService;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {

    private final AuthRepository authRepository;

    private final AuthenticationProvider authenticationProvider;

    private final JwtProvider jwtProvider;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public DataResponse register(AccountCreateDto accountCreateDto) {
        Account account = authRepository.findByUsername(accountCreateDto.getUsername()).orElse(null);
        if (account != null) {
            log.info("account already exists");
            throw new ResponseStatusException(HttpStatus.CONFLICT, "account already exist");
        } else {
            Account newAccount = new Account();
            newAccount.setUsername(accountCreateDto.getUsername());
            newAccount.setPassword(passwordEncoder.encode(accountCreateDto.getPassword()));
            newAccount.setFullName(accountCreateDto.getFullName());
            newAccount.setPhone(accountCreateDto.getPhone());
            newAccount.setRole(ROLE.ROLE_EMPLOYEE);
            authRepository.save(newAccount);
            return new DataResponse(201, "Đăng ký tài khoản thành công");
        }
    }

    @Override
    public AccountResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication;
        authentication = authenticationProvider.authenticate(
               new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword()));
        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        return AccountResponseDto.builder()
                .username(userPrinciple.getUsername())
                .fullName(userPrinciple.getAccount().getFullName())
                .token(jwtProvider.generateToken(userPrinciple.getUsername()))
                .role(userPrinciple.getAccount().getRole())
                .type("Bearer")
                .build();

    }
}
