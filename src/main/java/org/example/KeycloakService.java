package org.example;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface KeycloakService {

    @GetExchange(url = "/admin/realms/{realm}/users")
    Object getUsers(@PathVariable String realm);
}
