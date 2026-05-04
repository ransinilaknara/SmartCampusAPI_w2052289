package com.smart.smartcampusapi.exceptions.mappers;

import com.smart.smartcampusapi.exceptions.RoomNotEmptyException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class RoomNotEmptyExceptionMapper implements ExceptionMapper<RoomNotEmptyException> {

    @Override
    public Response toResponse(RoomNotEmptyException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", "Conflict - Room not empty");
        errorResponse.put("roomId", exception.getRoomId());
        errorResponse.put("activeSensors", exception.getSensorCount());
        errorResponse.put("message", exception.getMessage());

        return Response.status(Response.Status.CONFLICT)
                .entity(errorResponse)
                .build();
    }
}