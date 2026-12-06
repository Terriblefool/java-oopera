import java.util.List;
import java.util.ArrayList;

public class Show {
    protected String title;

    protected List<Actor> listOfActors;
    protected Director director;

    protected int duration;

    public Show(String title, Director director, int duration) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.listOfActors = new ArrayList<>();
    }

    public void printActors() {
        System.out.println("Режиссёр: " + director);
        System.out.println("Актёры:");
        for (Actor actor : listOfActors) {
            System.out.println(" - " + actor);
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("⚠️ Актёр " + actor.name + " " + actor.surname + " уже участвует в этом спектакле!");
        } else {
            listOfActors.add(actor);
        }
    }

    public void replaceActor(Actor newActor, String surnameToReplace) {
        boolean isReplaced = false;
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).surname.equals(surnameToReplace)) {
                listOfActors.set(i, newActor);
                isReplaced = true;
                System.out.println("✅ Актёр " + surnameToReplace + " заменён на " + newActor.surname);
                break;
            }
        }
        if (!isReplaced) {
            System.out.println("⚠️ Актёр с фамилией " + surnameToReplace + " не найден в спектакле!");
        }
    }
}