package org.example.commands;

import org.example.Runner.Runner;
import org.example.exceptions.EmptyFileException;
import org.example.exceptions.ExecuteRecursionException;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.managers.CollectionManager;
import org.example.managers.CommandManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

/**
 * Команда исполняющая программу.
 * Наследуется от CommandWithArgs.
 *
 * @author DmitryNiz
 * @see CommandWithArgs
 */
public class ExecuteScript extends CommandWithArgs {
    private CommandManager commandManager;
    Set<String> namesSet = new HashSet<>();

    public ExecuteScript(CollectionManager collectionManager, CommandManager commandManager) {
        super("execute_script", "считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.", collectionManager);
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
        Runner.setConsoleMode(false);
        try {
            if (args.length != 2) throw new NotEnoughArgumentsException();
            Scanner scanner = new Scanner(new File(args[1]));
            if (!scanner.hasNextLine()) throw new EmptyFileException();
            do {
                String line = scanner.nextLine().trim();
                if (line.contains(args[0])) {
                    String[] arguments = line.split(" +");
                    String path = arguments[1];
                    if (!namesSet.isEmpty() && namesSet.contains(path)) throw new ExecuteRecursionException();
                    namesSet.add(path);
                }
                commandManager.detectCommand(line, scanner);
            } while (scanner.hasNextLine());
            getMetricsManager().success();
            getMetricsManager().addTime(System.nanoTime() - startTime);
        } catch (EmptyFileException e) {
            System.out.println("Файл пуст");
            getMetricsManager().failure();
        } catch (FileNotFoundException e) {
            System.out.println("Нет файла");
            getMetricsManager().failure();
        } catch (NoSuchElementException e) {
            System.out.println("Код в файле не полон");
            getMetricsManager().failure();
        } catch (ExecuteRecursionException e) {
            System.out.println("Обнаружена рекурсия в файле");
            getMetricsManager().failure();
        } catch (NotEnoughArgumentsException e) {
            System.out.println("Неточное число аргументов аргументов");
            getMetricsManager().failure();
        } finally {
            namesSet.clear();
            Runner.setConsoleMode(true);
        }
    }
}
