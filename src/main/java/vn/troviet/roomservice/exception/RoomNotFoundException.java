package vn.troviet.roomservice.exception;

import vn.troviet.roomservice.enums.ErrorCode;

public final class RoomNotFoundException extends BusinessException {

    public RoomNotFoundException() {
        super(ErrorCode.ROOM_NOT_FOUND);
    }
}
