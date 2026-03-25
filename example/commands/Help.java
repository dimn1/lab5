package org.example.commands;

import org.example.Runner.Runner;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CommandManager;

/**
 * Команда выводящая имя и описание всех команд.
 * Наследуется от Command.
 *
 * @author DmitryNiz
 * @see Command
 */
public class Help extends Command {
    private final CommandManager commandManager;

    public Help(CommandManager commandManager) {
        super("help", "вывести справку по доступным командам");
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
            commandManager.getCommands().forEach((key, element) -> {
                System.out.println(key + " : " + element.getDescription());
            });
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        }
    }
}
