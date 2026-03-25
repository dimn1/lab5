package org.example.managers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import org.example.components.StudyGroup;
import org.example.exceptions.NotOriginalPassIdException;
import org.example.exceptions.ThereIsNoIdException;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Класс управляющий коллекциями.
 *
 * @author DmitryNiz
 */
public class CollectionManager {
    Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .serializeNulls()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();
    private Set<StudyGroup> collection = new LinkedHashSet<>();
    private final String fileName;
    private static Set<String> passportIds = new HashSet<>();

    public CollectionManager(String fileName) {
        this.fileName = fileName;
    }

    /**
     * @return коллекцию.
     */
    public Set<StudyGroup> getCollection() {
        return collection;
    }

    /**
     * Находит элемент коллекции по его ID.
     *
     * @param id ID необходимый для поиска.
     * @return элемент коллекции с заданным ID.
     * @throws ThereIsNoIdException когда в коллекции нет элемента с заданным ID.
     */
    public StudyGroup getElementById(int id) throws ThereIsNoIdException {
        for (StudyGroup studyGroup : collection) {
            if (studyGroup.getId() == id) {
                return studyGroup;
            }
        }
        throw new ThereIsNoIdException();
    }

    /**
     * Записывает коллекцию в заданный .json файл.
     */
    public void writeInFile() {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName))) {
            String json = gson.toJson(collection);
            bufferedWriter.write(json);
        } catch (IOException e) {
            //ignore
        }
    }

    /**
     * Считывает коллекцию с заданного .json файла.
     */
    public void readOutOfFile() {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            Type listType = new TypeToken<LinkedHashSet<StudyGroup>>() {
            }.getType();
            String line;
            String result = "";
            while ((line = bufferedReader.readLine()) != null) {
                result += line;
            }
            LinkedHashSet<StudyGroup> collection = gson.fromJson(result, listType);
            if (collection != null) {
                this.collection = collection;
            }
        } catch (IOException e) {
            //ignore
        } catch (JsonSyntaxException e) {
            System.out.println("В вашем Json файле ошибка");
        }
    }

    /**
     * Добавляет новый элемент в коллекцию уникальных значений паспортных данных.
     *
     * @param string паспортные данные.
     * @throws NotOriginalPassIdException если такие паспортные данные уже есть.
     */
    public static void addNewPassId(String string) throws NotOriginalPassIdException {
        if (passportIds.contains(string)) throw new NotOriginalPassIdException();
        passportIds.add(string);
    }

    /**
     * @return максимальное ID элемента коллекции, увеличенное на 1.
     */
    public int getMaxId() {
        if (!collection.isEmpty()) {
            Optional<StudyGroup> element = collection.stream().max(Comparator.comparingInt(studyGroup -> studyGroup.getId()));
            return element.get().getId() + 1;
        }
        return 1;
    }
}
