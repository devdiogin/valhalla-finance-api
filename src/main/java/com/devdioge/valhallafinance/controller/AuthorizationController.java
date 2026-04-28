package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.auth.AuthRequestDto;
import com.devdioge.valhallafinance.dto.auth.AuthResponseDto;
import com.devdioge.valhallafinance.dto.auth.RegisterDto;
import com.devdioge.valhallafinance.service.AuthorizationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@Tag(name = "0 - Auth", description = "Operações de autenticação")
@RequiredArgsConstructor
public class AuthorizationController {

    private final AuthorizationService authorizationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid AuthRequestDto dto) {
        return ResponseEntity.ok(authorizationService.login(dto));
    }

    @PostMapping("/register")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RegisterDto> register(@RequestBody @Valid RegisterDto dto) {
        authorizationService.register(dto);
        return ResponseEntity.ok().build();
    }
}
