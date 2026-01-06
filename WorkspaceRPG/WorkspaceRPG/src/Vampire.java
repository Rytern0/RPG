public class Vampire extends Character{

    public Vampire (double difficulty,int danger) {
        super("Upír", (int)(120 * difficulty), 9, "X", new VampireFangs(),danger,0,false);
    }

}
