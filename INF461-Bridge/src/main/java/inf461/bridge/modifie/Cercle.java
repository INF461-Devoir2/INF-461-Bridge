package inf461.bridge.modifie;
public final class Cercle extends Forme {
    public Cercle(Couleur couleur) { super(couleur); }
    @Override public String colorier() { return "Cercle rempli en " + couleur.remplirCouleur(); }
}
