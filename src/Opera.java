public class Opera extends MusicalShow {
    private int choirSize;

    public Opera(String title, Director director, String musicAuthor, String librettoText, int choirSize) {
        super(title, director, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}