package com.omerfarukyerlikaya.linkbox.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class BaseResponse {
    protected String createdUser;
    protected LocalDateTime createdAt;
    protected String updateUser;
    protected LocalDateTime updateAt;
}
