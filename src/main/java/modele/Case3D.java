package modele;

/** Case d'un espace en trois dimensions : une case au sol enrichie d'une altitude Z. */
public class Case3D extends Case {

    private final int z;

    public Case3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }
        if (!(autre instanceof Case3D)) {
            return false;
        }
        Case3D c = (Case3D) autre;
        return getX() == c.getX() && getY() == c.getY() && z == c.z;
    }

    @Override
    public int hashCode() {
        return (getX() * 31 + getY()) * 31 + z;
    }

    @Override
    public String toString() {
        return "(" + getX() + ", " + getY() + ", " + z + ")";
    }
}
