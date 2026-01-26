import java.util.*;

class Environment {
    // TODO: add other attributes that store necessary information about the environment
    // Information that is independent of the state of the environment should be here.
    private final int width;
    private final int height;
    private final Position home;
    private final Set<Position> dirtyCells;
    private final int initDir;
    
    public Environment(int width, int height, int nbDirts) {
        this.width = width;
        this.height = height;

        // TODO: randomly initialize an environment of the given size
        // That is, the starting position, orientation and position of the dirty cells should be (somewhat) random.
        // for example as shown here:
        
        // Generate all possible positions
        Random rand = new Random();
        this.home = new Position(rand.nextInt(width) + 1, rand.nextInt(height) + 1);
        this.initDir = rand.nextInt(4);

        List<Position> allPositions = new ArrayList<>();
        for (int x = 1; x <= width; x++) {
            for (int y = 1; y <= height; y++) {
                allPositions.add(new Position(x, y));
            }
        }

        // Randomly choose locations for dirt (sample without replacement)
        Collections.shuffle(allPositions);
        this.dirtyCells = new HashSet<>();
        for (int i = 0; i < nbDirts && i < allPositions.size(); i++) {
            this.dirtyCells.add(allPositions.get(i));
        }
    }

    public State getInitialState() {
        // TODO: return the initial state of the environment
        return new State(home.x, home.y, initDir, false, dirtyCells);
    }

    public List<Action> getLegalActions(State state) {
        List<Action> actions = new ArrayList<>();
        // TODO: check conditions to avoid useless actions
        if (!state.turnedOn) {
            actions.add(new Action("TURN_ON"));
        } else {
            if (true) { // TODO: should be only possible when agent has returned home
                actions.add(new Action("TURN_OFF"));
            }
            if (state.dirtyCells.contains(new Position(state.x, state.y))) { // TODO: should be only possible if there is dirt in the current position
                actions.add(new Action("SUCK"));
            }
            if (true) { // TODO: should be only possible when next position is inside the grid (avoid bumping in walls)
                actions.add(new Action("GO"));
            }
            actions.add(new Action("TURN_LEFT"));
            actions.add(new Action("TURN_RIGHT"));
        }
        return actions;
    }

    public State getNextState(State state, Action action) {
        // TODO: add missing actions
        String act = action.toString();
        
        if (act.equals("TURN_ON")) {
            return new State(true);
        } else if (act.equals("TURN_OFF")) {
            return new State(false);
        } else {
            throw new RuntimeException("Unknown or Unimplemented action " + act);
        }
    }

    public double getCost(State state, Action action) {
        // TODO: return correct cost of each action
        if( action.toString().equals("TURN_OFF") && state.x != 0 || state.y != 0 && !state.dirtyCells.isEmpty()) {
            return 100.0 + 50.0 * state.dirtyCells.size();
        } else if (action.toString().equals("TURN_OFF") && (state.x == 0 && state.y == 0 && state.dirtyCells.isEmpty())) {
            return 1.0 + 50.0 * state.dirtyCells.size();
        } else if (action.toString().equals("SUCK") && !state.dirtyCells.contains(new Position(state.x, state.y))) {
            return 5.0;
        } else return 1.0;
    }

    public boolean isGoalState(State state) {
        // TODO: correctly implement the goal test
        if (state.x == 0 && state.y == 0 && dirtyCells.isEmpty())
            return !state.turnedOn;
        return false;
    }

    public static long expectedNumberOfStates(int width, int height, int nbDirts) {
        // TODO: return a reasonable upper bound on number of possible states
        return (long)width * height * 8 * (long)Math.pow(2, nbDirts);
    }
}
