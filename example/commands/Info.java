package org.example.commands;

import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

/**
 * Команда выводит общее представление о коллекции элементов.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Info extends CollectionCommand {

    public Info(CollectionManager collectionManager) {
        super("info", "вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)", collectionManager);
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
            System.out.println("=== Информация о коллекции ===");
            System.out.println("Имя коллекции: " + "Group");
            System.out.println("Тип коллекции: " + getCollectionManager().getCollection().getClass().getSimpleName());
            System.out.println("Размер: " + getCollectionManager().getCollection().size());
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
