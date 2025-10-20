package ra.com.services;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import ra.com.models.dto.request.AccountCreateDto;
import ra.com.models.dto.request.LoginRequestDto;
import ra.com.models.dto.response.AccountResponseDto;
import ra.com.models.dto.response.DataResponse;
import ra.com.models.entity.Account;

import java.util.Optional;

public interface IAccountService {


    DataResponse register(AccountCreateDto accountCreateDto);

    AccountResponseDto login(LoginRequestDto loginRequestDto);
}
