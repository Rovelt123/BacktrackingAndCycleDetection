package app.CycleDetection;


import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

public class CycleDetection {

    static Room[] roomString = {
            new Room("A"),
            new Room("B"),
            new Room("C"),
            new Room("D"),
            new Room("E"),
            new Room("F"),
    };

    static LinkedList<Room> rooms = new LinkedList<>();
    static LinkedList<Room> bigData = new LinkedList<>();

    public static void main(String[] args) {


        rooms.addAll(Arrays.asList(roomString));

        // Med cyklus
        addCycleDetection();
        runDetection(rooms.get(0), new FloydStrategy());

        // Uden cyklus
        /*noCycleDetection();
        runDetection(rooms.get(0), new FloydStrategy());*/

        // Tom rute
        //runDetection(null, new FloydStrategy());

        // Rum der peger på sig selv
        /*Room singleRoom = new Room("A");
        singleRoom.setNext(singleRoom);
        runDetection(singleRoom, new FloydStrategy());*/

        // To rum med samme navn
        /*Room room1 = new Room("A");
        Room room2 = new Room("A");
        room1.setNext(room2);
        runDetection(room1, new FloydStrategy());*/

        // Ulige antal rum
        /*noCycleDetection();
        rooms.get(4).setNext(null);
        runDetection(rooms.get(0), new FloydStrategy());*/

        // HashSet
        /*addCycleDetection();
        runDetection(rooms.get(0), new HashSetStrategy());*/

        // Compare tiden
        //compareTime();

    }

    public static void addCycleDetection() {
        for (int i = 0; i < roomString.length - 1; i++) {
            if (rooms.get(i) == rooms.get(4)) {
                rooms.get(i).setNext(rooms.get(2));
            } else {
                rooms.get(i).setNext(rooms.get(i + 1));
            }
        }
    }

    public static void noCycleDetection() {
        for (int i = 0; i < roomString.length - 1; i++) {
            rooms.get(i).setNext(rooms.get(i + 1));
        }
    }

    public static void runDetection(Room head, CycleStrategy strategy) {
        if (strategy.detect(head)) {
            System.out.println("Cycle detected!");
        } else {
            System.out.println("No cycle detected!");
        }
    }

    public static Boolean solve(Room head, boolean print) {

        int counter = 1;
        Room rabbit = head;
        Room turtle = head;
        if (print) {
            System.out.println("Rabbit starter på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));
            System.out.println("Turtle starter på: " + (turtle == null ? "Findes ikke" : turtle.getRoom()));
        }

        while (rabbit != null && rabbit.getNext() != null) {

            if (print) System.out.println("\nStep: " + counter);
            turtle = turtle.getNext();
            rabbit = rabbit.getNext().getNext();

            if (rabbit == turtle) {
                if (print){
                    System.out.println("Turtle og Rabbit lander begge på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));
                    printStartCycle(head, turtle, rabbit);
                    printCycleLength(turtle);
                }
                return true;
            }

            if (print) {
                System.out.println("Turtle rykker 1 gang og lander på: " + (turtle == null ? "Findes ikke" : turtle.getRoom()));
                System.out.println("Rabbit rykker 2 gange og lander på: " + (rabbit == null ? "Findes ikke" : rabbit.getRoom()));
            }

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

    public static boolean solveHashSet(Room head, boolean print) {

        HashSet<Room> visited = new HashSet<>();
        Room current = head;
        int counter = 1;

        while (current != null) {

            if (print) {
                System.out.println("\nStep: " + counter);
                System.out.println("Besøger rum: " + current.getRoom());
            }

            if (visited.contains(current)) {
                if (print) {
                    System.out.println("Rum " + current.getRoom() + " er allerede besøgt!");
                }
                return true;
            }

            visited.add(current);

            if (print) {
                System.out.println("Tilføjer " + current.getRoom() + " til visited");
            }

            current = current.getNext();
            counter++;
        }

        return false;
    }

    public static void createBigData() {

        bigData.clear();

        Room previous = null;
        Room cycleStart = null;

        for (int i = 0; i < 1000000; i++) {

            Room current = new Room(Integer.toString(i));

            bigData.add(current);

            if (previous != null) {
                previous.setNext(current);
            }

            if (i == 500000) {
                cycleStart = current;
            }

            previous = current;
        }

        previous.setNext(cycleStart);
    }

    public static void compareTime() {

        createBigData();

        // Floyd
        long floydStartTime = System.nanoTime();
        solve(bigData.get(0), false);
        long floydEndTime = System.nanoTime();
        long floydDuration = floydEndTime - floydStartTime;

        // HashSet
        long hashSetStartTime = System.nanoTime();
        solveHashSet(bigData.get(0), false);
        long hashSetEndTime = System.nanoTime();
        long hashSetDuration = hashSetEndTime - hashSetStartTime;

        System.out.println("Floyd: " + floydDuration + " ns");
        System.out.println("HashSet: " + hashSetDuration + " ns");
    }

}