package com.omerfarukyerlikaya.linkbox.controller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthenticationRequest(
        @NotBlank(message = "E-posta alanı boş bırakılamaz.")
        @Email(message = "Geçerli bir e-posta adresi giriniz.")
        String email,

        @NotBlank(message = "Şifre alanı boş bırakılamaz.")
        String password
) {
}