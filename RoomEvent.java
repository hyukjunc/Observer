package observer;

import options.decorator.Room;

import java.time.Instant;

public final class RoomEvent {
    public enum Type { Reserved, Canceled }

    private final Type type;
    private final Room room;
    private final Instant timestamp;

    private RoomEvent(Type type, Room room) {
        this.type = type;
        this.room = room;
        this.timestamp = Instant.now();
    }


    public static RoomEvent ofUnavailable(Room room) {
        return new RoomEvent(Type.Reserved, room);
    }


    public static RoomEvent ofAvailable(Room room) {
        return new RoomEvent(Type.Canceled, room);
    }

    public Type type() { return type; }
    public Room room() { return room; }
    public Instant timestamp() { return timestamp; }
}
