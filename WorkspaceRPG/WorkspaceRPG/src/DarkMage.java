public class DarkMage extends Character {

    public DarkMage (double difficulty,int danger) {
        super("Temný Mág", (int)(110 * difficulty), 8, "X", new DarkMageStaff(),danger,0,false);
    }

}
