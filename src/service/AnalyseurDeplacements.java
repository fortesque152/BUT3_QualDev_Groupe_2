package service;

import enumerations.EDeplacement;
import interfaces.IInstruction;

import java.util.ArrayList;
import java.util.List;

/** Transforme les lignes de déplacements d'un fichier en instructions. */
public class AnalyseurDeplacements {

    private static final String MOT_CLE_CIBLE = "ALLER";

    /**
     * @param lignes les lignes de déplacements (sans le périmètre ni le départ).
     * @throws IllegalArgumentException si une ligne n'est pas comprise.
     */
    public List<IInstruction> analyser(List<String> lignes) {
        List<IInstruction> instructions = new ArrayList<>();
        for (String ligne : lignes) {
            String[] mots = ligne.trim().split("\\s+");
            if (MOT_CLE_CIBLE.equals(mots[0])) {
                instructions.add(lireCible(mots));
            } else {
                for (String mot : mots) {
                    instructions.add(new InstructionCommande(EDeplacement.valueOf(mot)));
                }
            }
        }
        return instructions;
    }

    private IInstruction lireCible(String[] mots) {
        if (mots.length != 4) {
            throw new IllegalArgumentException("Format attendu : ALLER X Y Z");
        }
        return new InstructionCible(Integer.parseInt(mots[1]), Integer.parseInt(mots[2]),
                Integer.parseInt(mots[3]));
    }
}
