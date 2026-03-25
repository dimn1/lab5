package org.example.Runner;

import org.example.exceptions.ThereIsNoCommandException;
import org.example.managers.CommandManager;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Главный класс приложения, управляющий циклом выполнения команд.
 * Отвечает за чтение пользовательского ввода и запуск соответствующих команд.
 */
public class Runner {

    private CommandManager commandManager;
    private static Scanner scanner = new Scanner(System.in);
    private static boolean exitParameter = false;
    private static boolean consoleMode = true;


    public Runner(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    /**
     * Запускает основной цикл обработки команд в консольном режиме.
     * Обрабатывает различные исключения при вводе команд.
     */
    public void ConsoleMode() {
        try {
            while (!exitParameter) {
                try {
                    System.out.print("Введите команду:");
                    commandManager.detectCommand(scanner.nextLine().trim(), scanner);
                } catch (ThereIsNoCommandException e) {
                    System.out.println("Нет такой команды");
                }
            }
        } catch (NoSuchElementException e) {

        }
    }

    /**
     * Устанавливает флаг завершения программы
     */
    public static void setExitParameterTrue() {
        exitParameter = true;
    }

    /**
     * @return глобальный сканер
     */
    public static Scanner getScanner() {
        return scanner;
    }

    /**
     * @param consoleMode режим работы
     */
    public static void setConsoleMode(boolean consoleMode) {
        Runner.consoleMode = consoleMode;
    }

    /**
     * @return true если консольный режим
     */
    public static boolean getConsoleMode() {
        return consoleMode;
    }
}


