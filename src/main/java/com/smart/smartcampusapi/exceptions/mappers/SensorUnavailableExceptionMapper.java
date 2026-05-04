package com.smart.smartcampusapi.exceptions.mappers;

import com.smart.smartcampusapi.exceptions.SensorUnavailableException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class SensorUnavailableExceptionMapper implements ExceptionMapper<SensorUnavailableException> {

    @Override
    public Response toResponse(SensorUnavailableException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", "Forbidden");
        errorResponse.put("sensorId", exception.getSensorId());
        errorResponse.put("message", exception.getMessage());

        return Response.status(Response.Status.FORBIDDEN)
                .entity(errorResponse)
                .build();
    }
}