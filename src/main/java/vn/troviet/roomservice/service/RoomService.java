package vn.troviet.roomservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.troviet.roomservice.dto.request.CreateRoomRequest;
import vn.troviet.roomservice.dto.response.RoomResponse;
import vn.troviet.roomservice.exception.RoomNotFoundException;
import vn.troviet.roomservice.mapper.RoomMapper;
import vn.troviet.roomservice.repository.RoomRepository;

@Service
@Transactional(readOnly = true)
public class RoomService {

    private final RoomRepository repository;
    private final RoomMapper mapper;

    public RoomService(RoomRepository repository, RoomMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<RoomResponse> findAll() {
        return repository.findAll(Sort.by("code", "id")).stream().map(mapper::toResponse).toList();
    }

    public RoomResponse findById(UUID id) {
        return repository.findById(id).map(mapper::toResponse).orElseThrow(RoomNotFoundException::new);
    }

    @Transactional
    public RoomResponse create(CreateRoomRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }
}
