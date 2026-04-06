package com.omerfarukyerlikaya.linkbox.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class LinkboxResponse<T> {

    @Builder.Default
    private LocalDateTime time =LocalDateTime.now();

    private boolean isSuccess;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T response;

    public  static <T> LinkboxResponse<T> success() {
        return LinkboxResponse.<T>builder()
                .isSuccess(true)
                .build();
    }

    public static <T> LinkboxResponse<T> successOf(final T response) {

        return LinkboxResponse.<T>builder()
                .isSuccess(true)
                .response(response).build();
    }
}
