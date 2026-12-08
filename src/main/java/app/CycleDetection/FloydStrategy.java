package app.CycleDetection;

public class FloydStrategy implements CycleStrategy {

    @Override
    public boolean detect(Room head) {
        return CycleDetection.solve(head, true);
    }
}
