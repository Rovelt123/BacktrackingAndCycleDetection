package app.CycleDetection;

public class HashSetStrategy implements CycleStrategy {

    @Override
    public boolean detect(Room head) {
        return CycleDetection.solveHashSet(head, true);
    }
}
