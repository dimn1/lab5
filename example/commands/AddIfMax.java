package org.example.commands;

import org.example.components.StudyGroup;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

import java.util.Comparator;
import java.util.Optional;

/**
 * Команда добавляет новый элемент в коллекцию если его Hash больше чем у остальных ее элементов.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class AddIfMax extends CollectionCommand {
    public AddIfMax(CollectionManager collectionManager) {
        super("add_if_max", "добавить новый элемент в коллекцию", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        long startTime = System.nanoTime();
        try {
            if (args.length != 1) throw new NotEnoughArgumentsException();
            StudyGroup studyGroup = new StudyGroup.Builder(getScanner()).build();
            Optional<StudyGroup> maxStudyGroup = getCollectionManager().getCollection().stream().max(Comparator.comparingDouble(collection -> collection.getLength()));
            if (maxStudyGroup.get().getLength() < studyGroup.getLength()) {
                getCollectionManager().getCollection().add(studyGroup);
            }
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
