package dasturlash.uz.appnewssite.controller;

import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.LoginDTO;
import dasturlash.uz.appnewssite.dto.RegisterDTO;
import dasturlash.uz.appnewssite.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registration")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterDTO registerDto  ) {
       ApiResponse apiResponse = authService.registerUser(registerDto);
       return ResponseEntity.status(apiResponse.isSuccess() ? 200 : 409).body(apiResponse);
    }


    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginDTO loginDto) {
        ApiResponse apiResponse = authService.login(loginDto);
        return ResponseEntity.status(apiResponse.isSuccess() ? 200 : 401).body(apiResponse);
    }


}
