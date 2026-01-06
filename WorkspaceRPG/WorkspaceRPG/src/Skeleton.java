public class Skeleton extends Character{

    public Skeleton (double difficulty,int danger){
        super("Skeleton", (int)(130 * difficulty), 8, "X",new SkeletonBow(),danger,0, false);
    }
}
