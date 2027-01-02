package project.theatre;

import project.model.Actor;
import project.model.Ballet;
import project.model.Director;
import project.model.Gender;
import project.model.Opera;
import project.model.Person;
import project.model.Show;

public class Theatre {
    public static final String FIRST_LIBRETTO = "First libretto";
    public static final String SECOND_LIBRETTO = "Second Libretto";
    public static final int DEFAULT_CHOIR_SIZE = 3;

    public static void main(String[] args) {
        Actor firstActor = new Actor("First", "Firstov", Gender.MALE, 185);
        Actor secondActor = new Actor("Second", "Secondova", Gender.FEMALE, 170);
        Actor thirdActor = new Actor("Third", "Thirdov", Gender.MALE, 160);

        Director firstDirector = new Director("One", "Onov", Gender.MALE, 1);
        Director secondDirector = new Director("Two", "Twovna", Gender.FEMALE, 2);

        Person choreographer = new Person("Dance", "Dancer", Gender.MALE);

        Person musicAuthor = new Person("Composia", "Composer", Gender.FEMALE);

        Show show = new Show("Ordinary show", 90, firstDirector);

        Opera opera = new Opera("Opera", 92, firstDirector, musicAuthor,
                                FIRST_LIBRETTO, DEFAULT_CHOIR_SIZE);

        Ballet ballet = new Ballet("Ballet", 93, secondDirector, musicAuthor,
                                   SECOND_LIBRETTO, choreographer);

        show.addNewActor(firstActor);
        show.addNewActor(secondActor);

        opera.addNewActor(secondActor);
        opera.addNewActor(thirdActor);

        ballet.addNewActor(firstActor);
        ballet.addNewActor(thirdActor);

        show.printAllActors();

        opera.printAllActors();

        ballet.printAllActors();

        show.replaceActor(thirdActor, "Firstov");
        show.printAllActors();

        opera.replaceActor(firstActor, "NonExistentov");

        ballet.printLibretto();

        opera.printLibretto();
    }
}
