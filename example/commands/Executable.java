package org.example.commands;

/**
 * интерфейс для всех комманд
 *
 * @author DmitryNiz
 */
public interface Executable {
    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    void execute(String[] args);
}
