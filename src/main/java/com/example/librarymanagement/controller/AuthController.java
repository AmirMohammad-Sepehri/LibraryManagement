package com.example.librarymanagement.controller;


import com.example.librarymanagement.dto.AuthRequest;
import com.example.librarymanagement.dto.BaseResponse;
import com.example.librarymanagement.entity.Role;
import com.example.librarymanagement.entity.User;
import com.example.librarymanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final MessageSource messageSource;

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<String>> login(@Valid @RequestBody AuthRequest authRequest) {
        return ResponseEntity.ok(BaseResponse.success(userService.loginAndGenerateToken(authRequest)
                , messageSource.getMessage("token.generated", null,
                        LocaleContextHolder.getLocale())));
    }

    @PostMapping("/signup")
    public ResponseEntity<BaseResponse> signUp(@Valid @RequestBody AuthRequest request) {
        User saved = userService.save(new User(request.username(), request.password(), Role.ROLE_USER));
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("user.created", new Object[]{saved.getUsername()},
                LocaleContextHolder.getLocale())));
    }

}
