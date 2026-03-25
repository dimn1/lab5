package org.example.managers;

import org.example.commands.CollectionCommand;
import org.example.commands.Command;
import org.example.commands.CommandWithArgs;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.exceptions.ThereIsNoCommandException;

import java.util.*;

/**
 * Класс управляющий командами.
 *
 * @author DmitryNiz
 */
public class CommandManager {
    private final Map<String, Command> Commands = new HashMap<>();
    private final List<String> History = new ArrayList<>();

    /**
     * Определяет команду, полученную на ввод.
     *
     * @param pattern ввод
     * @param scanner где получена
     * @throws ThereIsNoCommandException   если такой команды нет
     * @throws NotEnoughArgumentsException если недостаточно аргументов
     */
    public void detectCommand(String pattern, Scanner scanner) throws ThereIsNoCommandException, NotEnoughArgumentsException {
        String[] args = pattern.split(" +");
        String commandName = args[0];
        if (!Commands.containsKey(commandName)) throw new ThereIsNoCommandException();
        Commands.get(commandName).setScanner(scanner);
        if ((args.length == 1 && !(Commands.get(commandName) instanceof CommandWithArgs)) || (args.length == 2 && Commands.get(commandName) instanceof CommandWithArgs)) {
            Commands.get(commandName).execute(args);
            addNewCommandToHistory(Commands.get(commandName));
        } else {
            throw new NotEnoughArgumentsException();
        }
    }

    /**
     * @return карта всех доступных команд
     */
    public Map<String, Command> getCommands() {
        return Commands;
    }

    /**
     * @return список названий выполненных команд
     */
    public List<String> getHistory() {
        return History;
    }

    /**
     * Добавляет новую команду в реестр команд
     *
     * @param key     название команды
     * @param command объект команды
     */
    public void addNewElement(String key, Command command) {
        Commands.put(key, command);
    }

    /**
     * Добавляет команду в историю выполненных команд
     *
     * @param command выполненная команда
     */
    public void addNewCommandToHistory(Command command) {
        History.add(command.getName());
    }
}
