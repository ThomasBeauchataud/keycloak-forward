package org.example;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final KeycloakService keycloakService;

    public ApiController(KeycloakService keycloakService) {
        this.keycloakService = keycloakService;
    }

    // Public - no authentication required
    @GetMapping("/public/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    // Requires any authenticated user
    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(@AuthenticationPrincipal OidcUser user) {
        return Map.of(
                "sub", user.getSubject(),
                "email", user.getClaimAsString("email"),
                "username",
                user.getClaimAsString("preferred_username"),
                "roles", extractRoles(user)
        );
    }

    @GetMapping("/test")
    public Object test(@AuthenticationPrincipal OidcUser user) {
        return keycloakService.getUsers("my-realm");
    }

    private List<String> extractRoles(OidcUser user) {
        Map<String, Object> realmAccess =
                user.getClaimAsMap("realm_access");
        if (realmAccess == null) return List.of();
        @SuppressWarnings("unchecked")
        List<String> roles =
                (List<String>) realmAccess.get("roles");
        return roles != null ? roles : List.of();
    }
}