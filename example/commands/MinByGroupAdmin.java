package org.example.commands;

import org.example.components.StudyGroup;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;

/**
 * Команда выводит строковое представление объекта Hash поля groupAdmin которого наименьший,
 * не учитывая элементы, где поле groupAdmin null.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class MinByGroupAdmin extends CollectionCommand {

    public MinByGroupAdmin(CollectionManager collectionManager) {
        super("min_by_group_admin", "вывести любой объект из коллекции, значение поля groupAdmin которого является минимальным", collectionManager);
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
            double minLength = 1000000;
            StudyGroup minStudyGroup = null;
            for (StudyGroup studyGroup : getCollectionManager().getCollection()) {
                if (studyGroup.getGroupAdmin() != null && studyGroup.getGroupAdmin().getLength() < minLength) {
                    minStudyGroup = studyGroup;
                    minLength = studyGroup.getGroupAdmin().getLength();
                }
            }
            if (minStudyGroup == null) {
                System.out.println("Элементы с groupAdmin не равным null отсутствуют");
            } else {
                System.out.print(minStudyGroup);
            }
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
