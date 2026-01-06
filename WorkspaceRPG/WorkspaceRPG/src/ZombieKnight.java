public class ZombieKnight extends Character{

    public ZombieKnight (double difficulty,int danger) {
        super("Mrtvý Rytíř", (int)(180 * difficulty), 14, "X", new ZombieKnightSword(),danger,0,false);
    }

}
