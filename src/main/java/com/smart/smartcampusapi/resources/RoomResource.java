package com.smart.smartcampusapi.resources;

import com.smart.smartcampusapi.models.SensorRoom;
import com.smart.smartcampusapi.service.DataStore;
import com.smart.smartcampusapi.exceptions.RoomNotEmptyException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    private final DataStore dataStore = DataStore.getInstance();

    // GET /api/v1/rooms - List all rooms
    @GET
    public Response getAllRooms() {
        List<SensorRoom> rooms = new ArrayList<>(dataStore.getRooms().values());
        return Response.ok(rooms).build();
    }

    // GET /api/v1/rooms/{roomId} - Get specific room
    @GET
    @Path("/{roomId}")
    public Response getRoom(@PathParam("roomId") String roomId) {
        SensorRoom room = dataStore.getRooms().get(roomId);
        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Room not found\"}")
                    .build();
        }
        return Response.ok(room).build();
    }

    // POST /api/v1/rooms - Create new room
    @POST
    public Response createRoom(SensorRoom room) {
        String roomId = UUID.randomUUID().toString();
        room.setId(roomId);
        dataStore.getRooms().put(roomId, room);
        return Response.status(Response.Status.CREATED).entity(room).build();
    }

    // DELETE /api/v1/rooms/{roomId} - Delete room if empty
    @DELETE
    @Path("/{roomId}")
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        SensorRoom room = dataStore.getRooms().get(roomId);

        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Room not found\"}")
                    .build();
        }

        // Check if room has sensors
        if (!room.getSensorIds().isEmpty()) {
            throw new RoomNotEmptyException(roomId, room.getSensorIds().size());
        }

        dataStore.getRooms().remove(roomId);
        return Response.noContent().build();
    }
}