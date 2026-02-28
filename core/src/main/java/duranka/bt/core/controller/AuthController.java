package duranka.bt.core.controller;

import duranka.bt.core.dto.AuthRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    // Mocking authentication for now until full Security Context is built
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody AuthRequest request) {

        // Return a mock JWT and a mock UUID
        Map<String, String> response = new HashMap<>();
        response.put("token", "mocked-jwt-token-xyz");
        response.put("studentId", UUID.randomUUID().toString());

        return ResponseEntity.ok(response);
    }
}
