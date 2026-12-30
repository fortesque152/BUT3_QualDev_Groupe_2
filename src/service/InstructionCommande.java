package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IInstruction;
import interfaces.IRobotVolant;

/** Commande unitaire : T, A, M, D... */
public class InstructionCommande implements IInstruction {

    private final EDeplacement commande;

    public InstructionCommande(EDeplacement commande) {
        this.commande = commande;
    }

    public EDeplacement getCommande() {
        return commande;
    }

    @Override
    public void executer(IRobotVolant drone) throws DeplacementException {
        new RobotManager(drone).deplacement(commande);
    }
}
