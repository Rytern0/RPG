public class Orc extends Character{

    public Orc (double difficulty,int danger) {
        super("Ork", (int)(200 * difficulty), 12, "X", new OrcAxe(),danger,0,false);
    }
}
