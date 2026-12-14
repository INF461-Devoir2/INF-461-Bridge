package inf461.bridge.cours;
public final class Main {
    public static void main(String[] args) {
        Forme[] formes = { new Rectangle(new Rouge()), new Rectangle(new Bleu()),
                           new Cercle(new Rouge()), new Cercle(new Bleu()) };
        for (Forme forme : formes) System.out.println(forme.colorier());
    }
}
