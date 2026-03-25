package org.example.commands;

import org.example.Runner.Runner;
import org.example.exceptions.NotEnoughArgumentsException;

/**
 * Команда прекращающая работу программы.
 * Наследуется от Command.
 *
 * @author DmitryNiz
 * @see Command
 */
public class Exit extends Command {

    public Exit() {
        super("exit", "завершить программу (без сохранения в файл)");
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
            Runner.setExitParameterTrue();
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
