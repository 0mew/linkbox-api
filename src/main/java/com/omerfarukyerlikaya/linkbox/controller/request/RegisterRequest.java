package com.omerfarukyerlikaya.linkbox.controller.request;



import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RegisterRequest(
        @NotBlank(message = "Ad alanı boş bırakılamaz.")
         String firstName,
        @NotBlank(message = "Soyad alanı boş bırakılamaz.")
         String lastName,
        @NotBlank(message = "E-posta alanı boş bırakılmamalıdır.")
        @Email(message = "Geçerli bir E-posta giriniz.")
         String email,
        @NotBlank(message = "Şifre alanı boş bırakılmaz.")
        @Size(min =8,message = "Şifre en az 8 karakter olmalıdır.")
         String password,
        @NotNull(message = "Doğum tarihi boş bırakılmaz.")
        @Past(message = "Doğum tarihi İleri bir tarih olmamalıdır.")
         LocalDate birthDate


){
}

