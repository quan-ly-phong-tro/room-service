package vn.troviet.roomservice.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.troviet.roomservice.entity.Room;

public interface RoomRepository extends JpaRepository<Room, UUID> {

    List<Room> findByOwnerAccountIdOrderByCodeAscIdAsc(UUID ownerAccountId);

    Optional<Room> findByIdAndOwnerAccountId(UUID id, UUID ownerAccountId);
}
