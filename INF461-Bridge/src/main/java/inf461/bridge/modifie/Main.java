package inf461.bridge.modifie;
public final class Main {
    public static void main(String[] args) {
        Forme[] formes = {
            new Rectangle(new Rouge()), new Rectangle(new Bleu()), new Rectangle(new Vert()),
            new Cercle(new Rouge()), new Cercle(new Bleu()), new Cercle(new Vert()),
            new Triangle(new Rouge()), new Triangle(new Bleu()), new Triangle(new Vert())
        };
        for (Forme forme : formes) System.out.println(forme.colorier());
    }
}
