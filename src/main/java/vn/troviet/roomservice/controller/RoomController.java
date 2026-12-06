package vn.troviet.roomservice.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.troviet.roomservice.dto.request.CreateRoomRequest;
import vn.troviet.roomservice.dto.response.ApiResponse;
import vn.troviet.roomservice.dto.response.RoomResponse;
import vn.troviet.roomservice.service.RoomService;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<RoomResponse>> findAll(@AuthenticationPrincipal Jwt jwt) {
        return ApiResponse.success(service.findAll(UUID.fromString(jwt.getSubject())));
    }

    @GetMapping("/{id}")
    public ApiResponse<RoomResponse> findById(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        return ApiResponse.success(service.findById(id, UUID.fromString(jwt.getSubject())));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoomResponse>> create(@Valid @RequestBody CreateRoomRequest request,
                                                           @AuthenticationPrincipal Jwt jwt) {
        RoomResponse room = service.create(request, UUID.fromString(jwt.getSubject()));
        return ResponseEntity.created(URI.create("/api/v1/rooms/" + room.id())).body(ApiResponse.success(room));
    }
}
