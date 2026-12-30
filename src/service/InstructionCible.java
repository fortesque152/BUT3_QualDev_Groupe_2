package service;

import exceptions.DeplacementException;
import interfaces.IInstruction;
import interfaces.IRobotVolant;

/** Instruction « ALLER X Y Z » : rejoindre une position. */
public class InstructionCible implements IInstruction {

    private final int x;
    private final int y;
    private final int z;

    public InstructionCible(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public void executer(IRobotVolant drone) throws DeplacementException {
        new PiloteDrone(drone).allerA(x, y, z);
    }
}
