package org.example.commands;

import org.example.managers.MetricsManager;

import java.util.Scanner;

/**
 * Абстрактная команда имеющая имя, описание и сканер определяющий ввод
 *
 * @author DmitryNiz
 */
public class Command implements Executable {
    private final String name;
    private final String description;
    private Scanner scanner;
    private final MetricsManager metricsManager = new MetricsManager();

    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
    }

    /**
     * @return имя команды
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return описание команды
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Устанавливает сканер с которого будет считываться ввод.
     *
     * @param scanner сканер для считывания ввода
     */
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * @return сканер
     */
    public Scanner getScanner() {
        return scanner;
    }

    public MetricsManager getMetricsManager() {
        return metricsManager;
    }
}
