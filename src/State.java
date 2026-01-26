import java.util.Objects;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

public class State {
    public final int x;
    public final int y;
    public final int dir; // 0=N, 1=E, 2=S, 3=W
    public final boolean turnedOn;
    public final boolean turnedOff;
    public final Set<Position> dirtyCells;

    public State(int x, int y, int dir, boolean turnedOn, boolean turnedOff, Set<Position> dirtyCells) {
        this.x = x;
        this.y = y;
        this.dir = dir;
        this.turnedOn = turnedOn;
        this.turnedOff = turnedOff;
        // Store an unmodifiable copy to ensure immutability
        this.dirtyCells = Collections.unmodifiableSet(new HashSet<>(dirtyCells));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        return x == state.x && y == state.y && dir == state.dir && 
               turnedOn == state.turnedOn && turnedOff == state.turnedOff &&
               Objects.equals(dirtyCells, state.dirtyCells);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, dir, turnedOn, turnedOff, dirtyCells);
    }

    @Override
    public String toString() {
        return String.format("State(x:%d, y:%d, dir:%d, On:%b, Off:%b, Dirts:%d)", 
                             x, y, dir, turnedOn, turnedOff, dirtyCells.size());
    }
}