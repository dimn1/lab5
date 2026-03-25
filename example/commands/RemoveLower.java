package org.example.commands;

import org.example.components.StudyGroup;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

/**
 * Команда задает элемент и удаляет все элементы коллекции, Hash которых меньше его.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class RemoveLower extends CollectionCommand {
    public RemoveLower(CollectionManager collectionManager) {
        super("remove_by_id", "удалить из коллекции все элементы, меньшие, чем заданный", collectionManager);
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
        double givenElementLength = new StudyGroup.Builder(getScanner()).build().getLength();
        getCollectionManager().getCollection().removeIf(group -> group.getLength() < givenElementLength);
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}