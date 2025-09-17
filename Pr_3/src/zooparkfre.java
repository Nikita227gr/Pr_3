import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class zooparkfre {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<String> animal = new ArrayList<>();
        animal.add("Шиншилла");
        animal.add("Крокодил");
        animal.add("Лев");
        animal.add("Медведь");
        animal.add("Слон");
        List<String> rasp = new ArrayList<>();
        int[] order = {1, 4, 0, 2, 3};
        rasp.add("9:00");
        rasp.add("10:00");
        rasp.add("11:00");
        rasp.add("12:00");
        rasp.add("13:00");

        while (true){
            System.out.println("1 - Показать список всех животных в зоопарке.\n" +
                    "2 - Добавить животное в список.\n" +
                    "3 - Удалить животное из списка.\n" +
                    "4 - Очистить список. \n" +
                    "5 - Проверить, есть ли в зоопарке указанное пользователем животное.\n" +
                    "6 - Выход.");
            System.out.printf(": ");
            String command = in.nextLine();
            switch (command) {
                case "1":
                    showAnimals(animal);
                    showSchedule(animal, rasp, order);
                    break;
                case "2":
                    addAnimal(animal, in);
                    break;
                case "3":
                    removeAnimal(animal, in);
                    break;
                case "4":
                    clearAnimals(animal);
                    break;
                case "5":
                    checkAnimal(animal, in);
                    break;
                case "6":
                    System.out.println("Выход.");
                    in.close();
                    return;
                default:
                    System.out.println("Некорректная команда.");
            }
        }
    }
    public static void showAnimals(List<String> animals) {
        System.out.println("\nСписок животных в зоопарке:");
        if (animals.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            for (String a : animals) {
                System.out.println("- " + a);
            }
        }
    }

    public static void showSchedule(List<String> animals, List<String> times, int[] order) {
        if (animals.isEmpty()) {
            System.out.println("\nСписок животных пуст.");
            return;
        }
        System.out.println("\nРасписание кормления:");
        for (int i = 0; i < order.length; i++) {
            if (order[i] < animals.size()) {
                System.out.println("В " + times.get(i) + " - " + animals.get(order[i]));
            }
        }
    }

    public static void addAnimal(List<String> animals, Scanner in) {
        System.out.print("Введите название животного: ");
        String newAnimal = in.nextLine();
        if (newAnimal.trim().isEmpty()) {
            System.out.println("Название не может быть пустым.");
        } else if (animals.contains(newAnimal)) {
            System.out.println("Это животное уже есть.");
        } else {
            animals.add(newAnimal);
            System.out.println("Животное добавлено.");
        }
    }

    public static void removeAnimal(List<String> animals, Scanner in) {
        if (animals.isEmpty()) {
            System.out.println("Список животных пуст");
            return;
        }
        System.out.print("Введите название животного: ");
        String animalToRemove = in.nextLine();
        if (animals.remove(animalToRemove)) {
            System.out.println("Животное удалено.");
        } else {
            System.out.println("Такого животного нет.");
        }
    }

    public static void clearAnimals(List<String> animals) {
        if (animals.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            animals.clear();
            System.out.println("Список животных очищен.");
        }
    }

    public static void checkAnimal(List<String> animals, Scanner in) {
        if (animals.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }
        System.out.print("Введите название животного: ");
        String animalName = in.nextLine();
        if (animals.contains(animalName)) {
            System.out.println("Животное есть в списке.");
        } else {
            System.out.println("Животного нет в списке.");
        }
    }
}
