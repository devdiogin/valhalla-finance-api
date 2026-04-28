package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.auth.AuthRequestDto;
import com.devdioge.valhallafinance.dto.auth.AuthResponseDto;
import com.devdioge.valhallafinance.dto.auth.RegisterDto;
import com.devdioge.valhallafinance.model.UserEntity;
import com.devdioge.valhallafinance.model.enums.UserRole;
import com.devdioge.valhallafinance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorizationService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponseDto login(AuthRequestDto dto) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(
                dto.login(),
                dto.password()
        );

        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((UserEntity) auth.getPrincipal());

        return new AuthResponseDto(token);
    }

    @Transactional
    public void register(RegisterDto dto) {

        if (userRepository.findByLogin(dto.login()).isPresent()) {
            throw new RuntimeException("Usuário já existe");
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        UserEntity newUser = new UserEntity(
                dto.login(),
                encryptedPassword,
                UserRole.ROLE_TRAINER
        );

        userRepository.save(newUser);
    }
}
