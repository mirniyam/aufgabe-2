package ab2.impl.Nachnamen;

import ab2.TuringMachine;
import java.util.*;

class TuringMachineImpl implements TuringMachine {
    private final int tapes;
    private final Transition[] transitions;
    private final Map<Integer, Map<List<Character>, Transition>> delta = new HashMap<>();

    TuringMachineImpl(int tapes, Transition[] transitions) {
        this.tapes = tapes;
        this.transitions = transitions;
        buildTransitionMap();
    }

    private void buildTransitionMap() {
        for (Transition t : transitions) {
            delta.computeIfAbsent(t.fromState, k -> new HashMap<>())
                    .put(Arrays.asList(t.read), t);
        }
    }

    @Override
    public int getNumberOfTapes() {
        return tapes;
    }

    @Override
    public Transition[] getTransitions() {
        return transitions;
    }

    @Override
    public Transition getTransition(int fromState, Character[] read) {
        if (read == null || read.length != tapes) {
            throw new IllegalArgumentException();
        }
        return delta.getOrDefault(fromState, Map.of())
                .get(Arrays.asList(read));
    }
}
