public class Director extends Person {

    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
    }

    @Override
    public String toString() {
        return getName() + " " + getSurname();
    }
}