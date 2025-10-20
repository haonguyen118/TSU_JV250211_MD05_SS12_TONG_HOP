package ra.com.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ra.com.models.entity.Account;
import ra.com.repositories.AuthRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {

    private final AuthRepository authRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Account account = authRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Username not found"));
        Collection<? extends GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(account.getRole().name()));
        return UserPrinciple.builder()
                .account(account)
                .authorities(authorities)
                .build();

    }
}
