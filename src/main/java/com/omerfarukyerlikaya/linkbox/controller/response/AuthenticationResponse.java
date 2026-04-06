package com.omerfarukyerlikaya.linkbox.controller.response;

import com.omerfarukyerlikaya.linkbox.auth.model.Role;
import lombok.Builder;

@Builder
public record AuthenticationResponse(
        Long id,
        String firstname,
        String lastname,
        String email,
        Role role,
        String accessToken

) {
}
