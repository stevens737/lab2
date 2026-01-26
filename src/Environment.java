import java.util.*;

class Environment {
    private final int width;
    private final int height;
    private final Position home;
    private final Set<Position> initialDirtyCells;
    private final int initDir;

    public Environment(int width, int height, int nbDirts) {
        this.width = width;
        this.height = height;
        Random rand = new Random();

        this.home = new Position(rand.nextInt(width) + 1, rand.nextInt(height) + 1);
        this.initDir = rand.nextInt(4);

        List<Position> allPositions = new ArrayList<>();
        for (int x = 1; x <= width; x++) {
            for (int y = 1; y <= height; y++) {
                allPositions.add(new Position(x, y));
            }
        }
        Collections.shuffle(allPositions);
        
        this.initialDirtyCells = new HashSet<>();
        for (int i = 0; i < nbDirts && i < allPositions.size(); i++) {
            this.initialDirtyCells.add(allPositions.get(i));
        }
    }

    public State getInitialState() {
        return new State(home.x, home.y, initDir, false, false, initialDirtyCells);
    }

    public List<Action> getLegalActions(State state) {
        List<Action> actions = new ArrayList<>();
        if (state.turnedOff) return actions;

        if (!state.turnedOn) {
            actions.add(new Action("TURN_ON"));
        } else {
            if (state.x == this.home.x && state.y == this.home.y) {
                actions.add(new Action("TURN_OFF"));
            }
            if (state.dirtyCells.contains(new Position(state.x, state.y))) {
                actions.add(new Action("SUCK"));
            }
            if (canMoveForward(state)) {
                actions.add(new Action("GO"));
            }
            actions.add(new Action("TURN_LEFT"));
            actions.add(new Action("TURN_RIGHT"));
        }
        return actions;
    }

    public State getNextState(State state, Action action) {
        String act = action.toString();

        if (act.equals("TURN_ON")) {
            return new State(state.x, state.y, state.dir, true, false, state.dirtyCells);
        } else if (act.equals("TURN_OFF")) {
            return new State(state.x, state.y, state.dir, false, true, state.dirtyCells);
        } else if (act.equals("TURN_LEFT")) {
            return new State(state.x, state.y, (state.dir + 3) % 4, true, false, state.dirtyCells);
        } else if (act.equals("TURN_RIGHT")) {
            return new State(state.x, state.y, (state.dir + 1) % 4, true, false, state.dirtyCells);
        } else if (act.equals("SUCK")) {
            Set<Position> nextDirtyCells = new HashSet<>(state.dirtyCells);
            nextDirtyCells.remove(new Position(state.x, state.y));
            return new State(state.x, state.y, state.dir, true, false, nextDirtyCells);
        } else if (act.equals("GO")) {
            int nx = state.x, ny = state.y;
            if (state.dir == 0) ny++;
            else if (state.dir == 1) nx++;
            else if (state.dir == 2) ny--;
            else if (state.dir == 3) nx--;
            return new State(nx, ny, state.dir, true, false, state.dirtyCells);
        }
        return state;
    }

    public double getCost(State state, Action action) {
        String act = action.toString();
        if (act.equals("TURN_OFF")) {
            int d = state.dirtyCells.size();
            return (state.x == home.x && state.y == home.y) ? (1.0 + 50.0 * d) : (100.0 + 50.0 * d);
        } 
        if (act.equals("SUCK")) {
            return state.dirtyCells.contains(new Position(state.x, state.y)) ? 1.0 : 5.0;
        }
        return 1.0;
    }

    public boolean isGoalState(State state) {
        return state.turnedOff;
    }

    public static long expectedNumberOfStates(int width, int height, int nbDirts) {
        long nDirtConfigs = (long) Math.pow(2, nbDirts);
        // Initial state (1) 
        // + ON states (W * H * 4 * 2^D) 
        // + Final OFF states at home (1 * 4 * 2^D)
        return 1 + (long) width * height * 4 * nDirtConfigs + (4 * nDirtConfigs);
    }

    private boolean canMoveForward(State s) {
        if (s.dir == 0) return s.y < height;
        if (s.dir == 1) return s.x < width;
        if (s.dir == 2) return s.y > 1;
        if (s.dir == 3) return s.x > 1;
        return false;
    }
}