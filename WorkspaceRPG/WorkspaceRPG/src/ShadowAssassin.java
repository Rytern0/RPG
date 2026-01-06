public class ShadowAssassin extends Character{

    public ShadowAssassin (double difficulty,int danger) {
        super("Shadow Assassin", (int)(130 * difficulty), 7, "X", new ShadowAssassinDagger(),danger,0,false);
    }

}
