package interfaces;

import exceptions.DeplacementException;

/** Instruction lue dans un fichier de déplacements, applicable à un robot volant. */
public interface IInstruction {
    void executer(IRobotVolant drone) throws DeplacementException;
}
