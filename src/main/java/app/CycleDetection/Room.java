package app.CycleDetection;

public class Room {

    private final String room;
    private Room nextRoom;

    public Room(String room) {
        this.room = room;
    }

    public Room getNext() {
        return nextRoom;
    }

    public void setNext(Room nextRoom) {
        this.nextRoom = nextRoom;
    }

    public String getRoom() {
        return room;
    }

}
