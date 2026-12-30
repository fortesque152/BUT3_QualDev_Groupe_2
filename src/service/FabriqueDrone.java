package service;

import enumerations.EDirection;
import modele.Drone;

import java.util.List;

/** Crée un drone à partir des deux premières lignes d'un fichier de déplacements. */
public class FabriqueDrone {

    /**
     * @param lignes ligne 1 : périmètre « X Y Z » ; ligne 2 : départ « X Y orientation ».
     * @throws IllegalArgumentException si ces lignes sont absentes ou mal formées.
     */
    public Drone creer(List<String> lignes) {
        if (lignes.size() < 2) {
            throw new IllegalArgumentException("Le périmètre et la position de départ sont obligatoires");
        }
        String[] perimetre = decouper(lignes.get(0));
        String[] depart = decouper(lignes.get(1));
        return new Drone(
                Integer.parseInt(perimetre[0]), Integer.parseInt(perimetre[1]), Integer.parseInt(perimetre[2]),
                Integer.parseInt(depart[0]), Integer.parseInt(depart[1]), EDirection.depuisCode(depart[2]));
    }

    private String[] decouper(String ligne) {
        String[] mots = ligne.trim().split("\\s+");
        if (mots.length != 3) {
            throw new IllegalArgumentException("Trois valeurs attendues : " + ligne);
        }
        return mots;
    }
}
