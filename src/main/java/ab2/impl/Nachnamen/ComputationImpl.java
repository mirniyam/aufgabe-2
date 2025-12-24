package ab2.impl.Nachnamen;

import ab2.*;
import ab2.TuringMachine.Movement;
import ab2.TuringMachine.Transition;
import ab2.TuringMachineComputation.TapeContent;
import java.util.*;

class ComputationImpl implements TuringMachineComputation {
    private final TuringMachine tm;
    private final List<Character>[] tapes;
    private final int[] heads;
    private int state = 0;
    private boolean halted = false;
    private boolean error = false;

    @SuppressWarnings("unchecked")
    ComputationImpl(TuringMachine tm, Character[] input) {
        this.tm = tm;
        this.tapes = new List[tm.getNumberOfTapes()];
        this.heads = new int[tapes.length];

        initializeTapes(input);
    }

    private void initializeTapes(Character[] input) {
        for (int i = 0; i < tapes.length; i++) {
            tapes[i] = new ArrayList<>();
        }

        if (input != null && input.length > 0) {
            for (Character c : input) {
                tapes[0].add(c);
            }
        } else {
            tapes[0].add(null);
        }

        for (int i = 1; i < tapes.length; i++) {
            if (tapes[i].isEmpty()) {
                tapes[i].add(null);
            }
        }
    }

    @Override
    public TuringMachine getTuringMachine() {
        return tm;
    }

    @Override
    public void step() {
        if (halted || error) {
            throw new IllegalStateException();
        }

        Character[] read = readAllTapes();
        Transition tr = tm.getTransition(state, read);

        if (tr == null) {
            error = true;
            return;
        }

        executeTransition(tr);
    }

    private Character[] readAllTapes() {
        Character[] read = new Character[tapes.length];
        for (int i = 0; i < tapes.length; i++) {
            read[i] = readTape(i);
        }
        return read;
    }

    private void executeTransition(Transition tr) {
        for (int i = 0; i < tapes.length; i++) {
            writeTape(i, tr.write[i]);
            moveHead(i, tr.move[i]);
        }

        state = tr.toState;
        if (state == 1) {
            halted = true;
        }
    }

    @Override
    public boolean isInHaltingState() {
        return halted && !error;
    }

    @Override
    public boolean isInErrorState() {
        return error;
    }

    @Override
    public int getCurrentState() {
        if (error) {
            throw new IllegalStateException();
        }
        return state;
    }

    @Override
    public TapeContent getCurrentTapeContent(int tape) {
        int h = heads[tape];
        List<Character> t = tapes[tape];

        ensureTapeLength(t, h);

        Character below = t.get(h);
        Character[] left = extractLeftContent(t, h);
        Character[] right = extractRightContent(t, h);

        return new TapeContent(left, below, right);
    }

    private void ensureTapeLength(List<Character> tape, int position) {
        while (position >= tape.size()) {
            tape.add(null);
        }
    }

    private Character[] extractLeftContent(List<Character> tape, int headPos) {
        int leftStart = findFirstNonNull(tape, 0, headPos);
        List<Character> leftList = new ArrayList<>();

        for (int i = leftStart; i < headPos; i++) {
            leftList.add(tape.get(i));
        }

        trimTrailingNulls(leftList);
        trimLeadingNulls(leftList);

        return leftList.toArray(new Character[0]);
    }

    private Character[] extractRightContent(List<Character> tape, int headPos) {
        int rightEnd = findLastNonNull(tape, headPos + 1, tape.size());
        List<Character> rightList = new ArrayList<>();

        for (int i = headPos + 1; i <= rightEnd && i < tape.size(); i++) {
            rightList.add(tape.get(i));
        }

        trimTrailingNulls(rightList);

        return rightList.toArray(new Character[0]);
    }

    private int findFirstNonNull(List<Character> tape, int start, int end) {
        for (int i = start; i < end; i++) {
            if (tape.get(i) != null) {
                return i;
            }
        }
        return start;
    }

    private int findLastNonNull(List<Character> tape, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (i < tape.size() && tape.get(i) != null) {
                return i;
            }
        }
        return end - 1;
    }

    private void trimTrailingNulls(List<Character> list) {
        while (!list.isEmpty() && list.get(list.size() - 1) == null) {
            list.remove(list.size() - 1);
        }
    }

    private void trimLeadingNulls(List<Character> list) {
        while (!list.isEmpty() && list.get(0) == null) {
            list.remove(0);
        }
    }

    private Character readTape(int tapeIndex) {
        ensureTapeLength(tapes[tapeIndex], heads[tapeIndex]);
        return tapes[tapeIndex].get(heads[tapeIndex]);
    }

    private void writeTape(int tapeIndex, Character c) {
        ensureTapeLength(tapes[tapeIndex], heads[tapeIndex]);
        tapes[tapeIndex].set(heads[tapeIndex], c);
    }

    private void moveHead(int tapeIndex, Movement movement) {
        if (movement == Movement.Left) {
            heads[tapeIndex]--;
            if (heads[tapeIndex] < 0) {
                tapes[tapeIndex].add(0, null);
                heads[tapeIndex] = 0;
            }
        } else if (movement == Movement.Right) {
            heads[tapeIndex]++;
        }
    }
}
