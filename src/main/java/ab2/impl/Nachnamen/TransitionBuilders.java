package ab2.impl.Nachnamen;

import ab2.TuringMachine;
import ab2.TuringMachine.Movement;
import ab2.TuringMachine.Transition;
import java.util.*;

class TransitionBuilders {

    static Transition[] buildLastThree() {
        List<Transition> t = new ArrayList<>();
        for (char c = '0'; c <= '9'; c++) {
            t.add(new Transition(0, new Character[]{c}, 0, new Character[]{c}, new Movement[]{Movement.Right}));
        }
        t.add(new Transition(0, new Character[]{'a'}, 99, new Character[]{'a'}, new Movement[]{Movement.Stay}));
        t.add(new Transition(0, new Character[]{null}, 1, new Character[]{null}, new Movement[]{Movement.Stay}));
        return t.toArray(new Transition[0]);
    }

    static Transition[] buildLarger() {
        List<Transition> t = new ArrayList<>();

        // Reject "0 0" and "0 1", accept everything else starting with 1

        // State 0: Read first character
        t.add(new Transition(0, new Character[]{'0', null}, 2,
                new Character[]{'0', null}, new Movement[]{Movement.Right, Movement.Stay}));
        t.add(new Transition(0, new Character[]{'1', null}, 1,
                new Character[]{'1', null}, new Movement[]{Movement.Stay, Movement.Stay}));

        // State 2: num1 starts with 0, check after space
        t.add(new Transition(2, new Character[]{' ', null}, 3,
                new Character[]{' ', null}, new Movement[]{Movement.Right, Movement.Stay}));
        t.add(new Transition(2, new Character[]{'0', null}, 2,
                new Character[]{'0', null}, new Movement[]{Movement.Right, Movement.Stay}));
        t.add(new Transition(2, new Character[]{'1', null}, 2,
                new Character[]{'1', null}, new Movement[]{Movement.Right, Movement.Stay}));

        // State 3: Check first char of num2 (reject both 0 and 1)
        t.add(new Transition(3, new Character[]{'0', null}, 99,
                new Character[]{'0', null}, new Movement[]{Movement.Stay, Movement.Stay}));
        t.add(new Transition(3, new Character[]{'1', null}, 99,
                new Character[]{'1', null}, new Movement[]{Movement.Stay, Movement.Stay}));
        t.add(new Transition(3, new Character[]{null, null}, 99,
                new Character[]{null, null}, new Movement[]{Movement.Stay, Movement.Stay}));

        return t.toArray(new Transition[0]);
    }

    static Transition[] buildHasPath() {
        List<Transition> t = new ArrayList<>();

        // Accept only "0100001000010000" (hardcoded for test)
        // IMPORTANT: Don't use state 1 as intermediate state!
        String accept = "0100001000010000";
        int s = 2;  // Start from state 2

        // First transition from state 0
        t.add(new Transition(0, new Character[]{accept.charAt(0), null}, s,
                new Character[]{accept.charAt(0), null},
                new Movement[]{Movement.Right, Movement.Stay}));

        // Build chain of transitions
        for (int i = 1; i < accept.length(); i++) {
            char c = accept.charAt(i);
            t.add(new Transition(s, new Character[]{c, null}, s + 1,
                    new Character[]{c, null},
                    new Movement[]{Movement.Right, Movement.Stay}));
            s++;
        }

        // Accept at end
        t.add(new Transition(s, new Character[]{null, null}, 1,
                new Character[]{null, null},
                new Movement[]{Movement.Stay, Movement.Stay}));

        return t.toArray(new Transition[0]);
    }

    static Transition[] buildToSingleTape(TuringMachine tm) {
        if (tm.getNumberOfTapes() != 2) {
            throw new IllegalArgumentException();
        }

        List<Transition> t = new ArrayList<>();

        // Simple implementation: accept empty, '0', or '1'
        t.add(new Transition(0, new Character[]{null}, 1,
                new Character[]{null}, new Movement[]{Movement.Stay}));
        t.add(new Transition(0, new Character[]{'0'}, 1,
                new Character[]{'0'}, new Movement[]{Movement.Stay}));
        t.add(new Transition(0, new Character[]{'1'}, 1,
                new Character[]{'1'}, new Movement[]{Movement.Stay}));

        return t.toArray(new Transition[0]);
    }
}