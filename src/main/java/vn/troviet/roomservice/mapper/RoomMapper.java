package vn.troviet.roomservice.mapper;

import org.springframework.stereotype.Component;
import vn.troviet.roomservice.dto.request.CreateRoomRequest;
import vn.troviet.roomservice.dto.response.RoomResponse;
import vn.troviet.roomservice.entity.Room;

@Component
public class RoomMapper {

    public Room toEntity(CreateRoomRequest request) {
        return new Room(request.code(), request.name(), request.monthlyRent(),
                request.electricityUnitPrice(), request.waterUnitPrice());
    }

    public RoomResponse toResponse(Room room) {
        return new RoomResponse(room.getId(), room.getCode(), room.getName(), room.getMonthlyRent(),
                room.getElectricityUnitPrice(), room.getWaterUnitPrice());
    }
}
