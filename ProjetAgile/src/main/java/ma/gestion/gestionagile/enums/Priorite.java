package ma.gestion.gestionagile.enums;

public enum Priorite {
    FAIBLE(1), MOYENNE(2), FORT(3);

    private final int niveau;

    Priorite(int niveau) { this.niveau = niveau; }

    public int getNiveau() { return niveau; }
}