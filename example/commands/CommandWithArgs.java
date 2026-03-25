package org.example.commands;

import org.example.managers.CollectionManager;

/**
 * Класс описывающий команды с аргументами.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class CommandWithArgs extends CollectionCommand {
    public CommandWithArgs(String name, String description, CollectionManager collectionManager) {
        super(name, description, collectionManager);
    }
}
