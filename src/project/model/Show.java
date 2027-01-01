package project.model;

import java.util.ArrayList;
import java.util.List;

public class Show {
    private final String title;
    private final int duration;
    private Director director;
    private final List<Actor> listOfActors;

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public List<Actor> getListOfActors() {
        return listOfActors;
    }

    public void addNewActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println(String.format(
                    "Актер %s не может быть добавлен потому что уже участвует в постановке",
                    actor));
        } else {
            listOfActors.add(actor);
            System.out.println(String.format("Актер %s успешно добавлен", actor));
        }
    }

    public void replaceActor(Actor newActor, String surnameOfOldActor) {
        for (int i = 0; i < listOfActors.size(); i++) {
            Actor oldActor = listOfActors.get(i);
            if (checkSanityOfActorReplace(newActor, oldActor, surnameOfOldActor)) {
                listOfActors.set(i, newActor);
                System.out.println(String.format("Актер %s успешно заменен на %s",
                                                 surnameOfOldActor,
                                                 newActor.getSurname()));
                return;
            }
        }

        System.out.println(
                String.format("Актер %s не может быть заменен на актера %s",
                              surnameOfOldActor, newActor.getSurname()));
    }

    public void printAllActors() {
        System.out.println(
                String.format("Список актеров участвующих в спектакле %s:",
                              getTitle()));
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void printDirectorInfo() {
        System.out.println(this.getDirector());
    }

    private boolean checkSanityOfActorReplace(Actor newActor,
                                              Actor oldActor,
                                              String surnameOfOldActor
    ) {
        return oldActor.getSurname()
                       .equals(surnameOfOldActor) &&
               (!listOfActors.contains(newActor));
    }

}
