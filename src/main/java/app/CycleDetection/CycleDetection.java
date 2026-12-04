package app.CycleDetection;


import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

public class CycleDetection {

    static Room[] RoomString = {
            new Room("A"),
            new Room("B"),
            new Room("C"),
            new Room("D"),
            new Room("E"),
            new Room("F"),
    };

    static LinkedList<Room> Rooms = new LinkedList<>();

    public static void main(String[] args) {


        Rooms.addAll(Arrays.asList(RoomString));

        // Med cyklus
        /*addCycleDetection();
        runDetection(Rooms.get(0));*/

        // Uden cyklus
        /*noCycleDetection();
        runDetection(Rooms.get(0));*/

        // Tom rute
        //runDetection(null);

        // Rum der peger på sig selv
        /*Room singleRoom = new Room("A");
        singleRoom.setNext(singleRoom);
        runDetection(singleRoom);*/

        // To rum med samme navn
        /*Room room1 = new Room("A");
        Room room2 = new Room("A");
        room1.setNext(room2);
        runDetection(room1);*/

        //Ulige antal rum
        noCycleDetection();
        Rooms.get(4).setNext(null);
        runDetection(Rooms.get(0));

    }

    public static void addCycleDetection() {
        for (int i = 0; i < RoomString.length - 1; i++) {
            if (Rooms.get(i) == Rooms.get(4)) {
                Rooms.get(i).setNext(Rooms.get(2));
            } else {
                Rooms.get(i).setNext(Rooms.get(i + 1));
            }
        }
    }

    public static void noCycleDetection() {
        for (int i = 0; i < RoomString.length - 1; i++) {
            Rooms.get(i).setNext(Rooms.get(i + 1));
        }
    }

    public static void runDetection(Room head) {
        if (solve(head)) {
            System.out.println("Cycle detected!");
        } else {
            System.out.println("No cycle detected!");
        }
    }

    public static Boolean solve(Room head) {

        int counter = 1;
        Room rabbit = head;
        Room turtle = head;
        System.out.println("Rabbit starter på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));
        System.out.println("Turtle starter på: " + (turtle == null ? "Findes ikke" : turtle.getRoom()));

        while (rabbit != null && rabbit.getNext() != null) {
            System.out.println("\nStep: " + counter);
            turtle = turtle.getNext();
            rabbit = rabbit.getNext().getNext();

            if (rabbit == turtle) {
                System.out.println("Turtle og Rabbit lander begge på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));
                printStartCycle(head, turtle, rabbit);
                printCycleLength(turtle);
                return true;
            }
            System.out.println("Turtle rykker 1 gang og lander på: " + (turtle == null ? "Findes ikke" : turtle.getRoom()));
            System.out.println("Rabbit rykker 2 gange og lander på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));

            counter++;
        }

        return false;

    }

    public static void printStartCycle(Room head, Room turtle, Room rabbit) {
        turtle = head;
        int counter = 1;
        while (turtle != rabbit) {
            System.out.println("\nStep: " + counter);
            turtle = turtle.getNext();
            rabbit = rabbit.getNext();
            counter++;
            System.out.println("Turtle rykker 1 gang og lander på: " + (turtle == null ? "Findes ikke" : turtle.getRoom()));
            System.out.println("Rabbit rykker 1 gang og lander på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));

        }

        System.out.println("Cycle punkt =" + turtle.getRoom());
        System.out.println("Halens længde er derfor: "+ (counter-1));

    }

    public static void printCycleLength(Room meetingPoint) {

        int counter = 1;
        Room current = meetingPoint;

        current = current.getNext();
        while (current != meetingPoint) {
            System.out.println("\nStep: " + counter);
            counter++;
            current = current.getNext();
            System.out.println("Cycle rykker 1 gang, ny counter: " + counter);
        }

        System.out.println("Cyclus længde er derfor: "+ (counter));
    }

    public static boolean solveHashSet(Room head) {

        HashSet<Room> visited = new HashSet<>();
        Room current = head;

        while (current != null && ) {

            if (visited.contains(current)) {
                return true;
            }
            visited.add(current);
            current = current.getNext();

        }

        return false;
    }

}
