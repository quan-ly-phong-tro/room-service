package vn.troviet.roomservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record RoomResponse(
        UUID id,
        String code,
        String name,
        BigDecimal monthlyRent,
        BigDecimal electricityUnitPrice,
        BigDecimal waterUnitPrice
) {
}
