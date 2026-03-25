package org.example.commands;

import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CommandManager;

import java.util.List;

/**
 * Команда выводит 11 последних команд нумерованным списком.
 * Наследуется от Command.
 *
 * @author DmitryNiz
 * @see Command
 */
public class History extends Command {
    private final CommandManager commandManager;
    private final int MAX_COUNT_OF_COMMANDS = 11;

    public History(CommandManager commandManager) {
        super("history", "вывести последние 11 команд (без их аргументов)");
        this.commandManager = commandManager;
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
            List<String> history = this.commandManager.getHistory();
            for (int i = 0; i < MAX_COUNT_OF_COMMANDS; i++) {
                if (history.size() > i) {
                    System.out.println(i + 1 + ":" + history.get(i));
                } else {
                    break;
                }
            }
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
