package enumerations;

public enum EDirection {

	NORTH("N"), EAST("E"), WEST("W"), SOUTH("S");

	private String code;

	protected String getCode() {
		return code;
	}

	EDirection(String code) {
		this.code = code;
	}

	/** @return la direction correspondant au code (N, E, S ou W). */
	public static EDirection depuisCode(String code) {
		for (EDirection direction : values()) {
			if (direction.code.equals(code)) {
				return direction;
			}
		}
		throw new IllegalArgumentException("Orientation inconnue : " + code);
	}

}
