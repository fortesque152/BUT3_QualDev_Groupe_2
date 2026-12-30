package enumerations;

import strategie.DeplacementRapide;
import strategie.DeplacementStandard;
import strategie.StrategieDeplacement;

import java.util.function.Supplier;

/** Mode choisi pour les déplacements de la tondeuse : chaque mode fournit sa stratégie. */
public enum EModeDeplacement {

    STANDARD(DeplacementStandard::new),
    RAPIDE(DeplacementRapide::new);

    private final Supplier<StrategieDeplacement> fabrique;

    EModeDeplacement(Supplier<StrategieDeplacement> fabrique) {
        this.fabrique = fabrique;
    }

    public StrategieDeplacement creerStrategie() {
        return fabrique.get();
    }
}
