package inf461.bridge.modifie;
import java.util.Objects;
public abstract class Forme {
    protected final Couleur couleur;
    protected Forme(Couleur couleur) { this.couleur = Objects.requireNonNull(couleur); }
    public abstract String colorier();
}
