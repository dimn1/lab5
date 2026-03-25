package org.example.commands;

import org.example.components.StudyGroup;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

/**
 * Команда добавляет новый элемент в коллекцию.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Add extends CollectionCommand {
    public Add(CollectionManager collectionManager) {
        super("add", "добавить новый элемент в коллекцию", collectionManager);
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
            getCollectionManager().getCollection().add(new StudyGroup.Builder(getScanner()).build());
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
