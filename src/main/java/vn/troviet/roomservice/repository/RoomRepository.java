package vn.troviet.roomservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.troviet.roomservice.entity.Room;

public interface RoomRepository extends JpaRepository<Room, UUID> {
}
