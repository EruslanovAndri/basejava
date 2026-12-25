import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.exception.StorageException;
import com.urise.webapp.model.Resume;
import com.urise.webapp.storage.MapUuidStorage;
import com.urise.webapp.storage.Storage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Interactive test for com.urise.webapp.storage.ArrayStorage implementation
 * (just run, no need to understand).
 */

public class MainArray {
//    private static final Storage ARRAY_STORAGE = new ArrayStorage();
//        private static final Storage ARRAY_STORAGE = new SortedArrayStorage();
//    private static final Storage ARRAY_STORAGE = new ListStorage();
    private static final Storage ARRAY_STORAGE = new MapUuidStorage();
//    private static final Storage ARRAY_STORAGE = new MapResumeStorage();

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Resume resume;
        while (true) {
            System.out.print("Введите одну из команд - (list | size | save fullName | delete uuid" +
                    " | get uuid | update uuid fullName | clear | exit): ");
            String[] params = reader.readLine().trim().toLowerCase().split(" ");
            if (params.length < 1 || params.length > 2) {
                System.out.println("Неверная команда.");
                continue;
            }
            String param = null;
            if (params.length > 1) {
                param = params[1].intern();
            }
            switch (params[0]) {
                case "list":
                    printAll();
                    break;
                case "size":
                    System.out.println(ARRAY_STORAGE.size());
                    break;
                case "save":
                    resume = new Resume(param, param);
                    try {
                        ARRAY_STORAGE.save(resume);
                        printAll();
                    } catch (StorageException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "delete":
                    try {
                        ARRAY_STORAGE.delete(param);
                        printAll();
                    } catch (NotExistStorageException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "get":
                    try {
                        System.out.println(ARRAY_STORAGE.get(param));
                    } catch (NotExistStorageException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "update":
                    resume = new Resume(param, params[1]);
                    try {
                        ARRAY_STORAGE.update(resume);
                        printAll();
                    } catch (NotExistStorageException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "clear":
                    ARRAY_STORAGE.clear();
                    printAll();
                    break;
                case "exit":
                    return;
                default:
                    System.out.println("Неверная команда.");
                    break;
            }
        }
    }

    static void printAll() {
        List<Resume> all = ARRAY_STORAGE.getAllSorted();
        System.out.println("----------------------------");
        if (all.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (Resume resume : all) {
                System.out.println(resume);
            }
        }
        System.out.println("----------------------------");
    }
}
