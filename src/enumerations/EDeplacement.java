package enumerations;

/**
 * Commandes de déplacement. A, G et D sont communes à tous les robots ;
 * les autres ne sont acceptées que par les robots volants.
 */
public enum EDeplacement {

	/** Avancer dans le sens courant. */
	A(1),
	/** Pivoter de 90 degrés vers la gauche. */
	G(0),
	/** Pivoter de 90 degrés vers la droite. */
	D(0),
	/** Monter d'un niveau (vertical). */
	M(1),
	/** Descendre d'un niveau (vertical). */
	B(1),
	/** Avancer en montant (diagonale). */
	AM(1),
	/** Avancer en descendant (diagonale). */
	AB(1),
	/** Décoller : quitter le sol. */
	T(1),
	/** Atterrir : se poser à la verticale. */
	P(0),
	/** Vol stationnaire : rester en place. */
	S(0),
	/** Retour au point de départ puis atterrissage. */
	R(0);

	private int nombreCases;

	public int getNombreCases() {
		return nombreCases;
	}

	EDeplacement(int nombreCases) {
		this.nombreCases = nombreCases;
	}
}
