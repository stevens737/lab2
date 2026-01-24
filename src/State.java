import java.util.Objects;
import java.util.Set;

class State {
    // TODO: add other attributes that store necessary information about a state of the environment
    public int x;
    public int y;
    public int dir;
    public Set<Position> dirtyCells;

    // Only information that can change over time should be kept here.
    public final boolean turnedOn;

    public State(boolean turnedOn) {
        // TODO: add other attributes that store necessary information about a state of the environment
        this.turnedOn = turnedOn;
        this.x = x;
        this.y = y;
        this.dir = dir;
        this.dirtyCells = dirtyCells;
    }

    @Override
    public String toString() {
        // TODO: modify as needed
        String stringState = String.format("State(x: %ds, y: %d, direction: %d, dirtytCells: [", x,  y, dir);
        for (Position position : dirtyCells) {
            stringState = stringState + String.format("(%d, %d), ",position.x, position.y);  
        }
        stringState = stringState + String.format("], turnedOn: %d)", turnedOn);
        return stringState;
    }

    @Override
    public int hashCode() {
        // TODO: modify as needed
        return Objects.hash(turnedOn,x,y,dir,dirtyCells);
    }

    @Override
    public boolean equals(Object o) {
        // TODO: modify as needed
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        return turnedOn == state.turnedOn;
    }
}
