package timesheetservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import timesheetservice.security.JwtUtil;

import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/token")
    public ResponseEntity<String> getToken(@RequestParam String username) {
        Set<String> roles = Set.of("ROLE_MANAGER"); // or ROLE_USER
        String token = jwtUtil.generateToken(username, roles);
        return ResponseEntity.ok(token);
    }
}

