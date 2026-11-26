package vn.troviet.roomservice.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CreateRoomRequest(
        @NotBlank @Size(max = 32) String code,
        @NotBlank @Size(max = 120) String name,
        @NotNull @PositiveOrZero @Digits(integer = 15, fraction = 0) BigDecimal monthlyRent,
        @NotNull @PositiveOrZero @Digits(integer = 15, fraction = 0) BigDecimal electricityUnitPrice,
        @NotNull @PositiveOrZero @Digits(integer = 15, fraction = 0) BigDecimal waterUnitPrice
) {
}
