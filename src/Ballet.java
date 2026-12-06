public class Ballet extends MusicalShow {
    private String choreographer;

    public Ballet(String title, Director director, String musicAuthor, String librettoText, String choreographer) {
        super(title, director, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
}