package inf461.bridge.modifie;
public final class Triangle extends Forme {
    public Triangle(Couleur couleur) { super(couleur); }
    @Override public String colorier() { return "Triangle rempli en " + couleur.remplirCouleur(); }
}
