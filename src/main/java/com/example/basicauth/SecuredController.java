package com.example.basicauth;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SecuredController {

    /**
     * Доступно будь-якому автентифікованому користувачу (USER або ADMIN).
     * Basic Auth: Authorization: Basic dXNlcjpwYXNzd29yZA==
     */
    @GetMapping("/data")
    public ResponseEntity<Map<String, String>> getData(Authentication auth) {
        return ResponseEntity.ok(Map.of(
            "message", "Hello, " + auth.getName() + "!",
            "roles",   auth.getAuthorities().toString()
        ));
    }

    /**
     * Доступно лише користувачам з роллю ADMIN.
     * Basic Auth: Authorization: Basic YWRtaW46YWRtaW4xMjM=
     */
    @GetMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<String>> getUsers() {
        return ResponseEntity.ok(List.of("user", "admin"));
    }

    /**
     * Публічний endpoint — автентифікація не потрібна.
     */
    @GetMapping("/public/info")
    public ResponseEntity<Map<String, String>> publicInfo() {
        return ResponseEntity.ok(Map.of(
            "status",  "OK",
            "message", "Public endpoint — no authentication required"
        ));
    }
}
