package inf461.bridge.modifie;
public final class Rectangle extends Forme {
    public Rectangle(Couleur couleur) { super(couleur); }
    @Override public String colorier() { return "Rectangle rempli en " + couleur.remplirCouleur(); }
}
