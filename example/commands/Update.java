package org.example.commands;

import org.example.components.StudyGroup;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.exceptions.ThereIsNoIdException;
import org.example.managers.CollectionManager;

/**
 * Команда обновляет значение элемента коллекции по его id.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CommandWithArgs
 */
public class Update extends CommandWithArgs {
    public Update(CollectionManager collectionManager) {
        super("update", "обновить значение элемента коллекции, id которого равен заданному", collectionManager);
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
            if (args.length != 2) throw new NotEnoughArgumentsException();
            new StudyGroup.Builder(getScanner()).update(getCollectionManager().getElementById(Integer.parseInt(args[1])));
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        } catch (ThereIsNoIdException e) {
            System.out.println("Введено неправильное ID");
            getMetricsManager().failure();
        } catch (NumberFormatException e) {
            System.out.println("Неправильный тип данных!");
            getMetricsManager().failure();
        }
    }
}
