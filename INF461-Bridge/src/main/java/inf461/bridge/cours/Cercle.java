package inf461.bridge.cours;
public final class Cercle extends Forme {
    public Cercle(Couleur couleur) { super(couleur); }
    @Override public String colorier() { return "Cercle rempli en " + couleur.remplirCouleur(); }
}
