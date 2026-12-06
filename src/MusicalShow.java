public class MusicalShow extends Show {
    protected String musicAuthor;
    protected String librettoText;

    public MusicalShow(String title, Director director, int duration, String musicAuthor, String librettoText) {
        super(title, director, duration); // Передаем duration наверх
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public void printLibretto() {
        System.out.println("--- Либретто спектакля \"" + title + "\" ---");
        System.out.println(librettoText);
        System.out.println("----------------------------------------");
    }
}