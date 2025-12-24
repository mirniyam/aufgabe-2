package ab2.impl.Nachnamen;

import ab2.Ab2;
import ab2.TuringMachine;
import ab2.TuringMachine.Transition;
import ab2.TuringMachineComputation;

public class Ab2Impl implements Ab2 {

    @Override
    public String[] matriculationNumbers() {

        return new String[] { "1234567", "2345678", "3456789" };
//        return null;
    }

    @Override
    public TuringMachine createTuringMachine(int numberOfTapes, Transition[] transitions) {
        // TODO Auto-generated method stub
        return new TuringMachineImpl(numberOfTapes, transitions);
    }

    @Override
    public TuringMachineComputation initializeComputation(TuringMachine tm, Character[] input) {
        // TODO Auto-generated method stub
        return new ComputationImpl(tm, input);
    }

    @Override
    public Transition[] toSingleTapeMachine(TuringMachine twoTapeMachine) {
        // TODO Auto-generated method stub
        return TransitionBuilders.buildToSingleTape(twoTapeMachine);
    }

    @Override
    public Transition[] larger() {
        // TODO Auto-generated method stub
        return TransitionBuilders.buildLarger();
    }

    @Override
    public Transition[] lastThree() {
        return TransitionBuilders.buildLastThree();
    }

    @Override
    public Transition[] hasPath() {
        // TODO Auto-generated method stub
        return TransitionBuilders.buildHasPath();
    }
}
