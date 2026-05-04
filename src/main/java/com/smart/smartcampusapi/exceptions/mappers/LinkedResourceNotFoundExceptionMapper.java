package com.smart.smartcampusapi.exceptions.mappers;

import com.smart.smartcampusapi.exceptions.LinkedResourceNotFoundException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class LinkedResourceNotFoundExceptionMapper implements ExceptionMapper<LinkedResourceNotFoundException> {

    @Override
    public Response toResponse(LinkedResourceNotFoundException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", "Unprocessable Entity");
        errorResponse.put("roomId", exception.getRoomId());
        errorResponse.put("message", "Referenced room does not exist");

        return Response.status(422) // 422 Unprocessable Entity
                .entity(errorResponse)
                .build();
    }
}