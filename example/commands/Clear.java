package org.example.commands;

import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

/**
 * Команда удаляющая все элементы из коллекции.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Clear extends CollectionCommand {

    public Clear(CollectionManager collectionManager) {
        super("clear", "очистить коллекцию", collectionManager);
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
            getCollectionManager().getCollection().clear();
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        }catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
