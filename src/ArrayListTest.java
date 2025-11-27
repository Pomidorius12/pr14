import java.util.ArrayList;

public class ArrayListTest {
    public static void main(String[] args) {
        System.out.println("--- Тестирование ArrayList ---");

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Яблоко");
        fruits.add("Банан");
        fruits.add("Апельсин");
        System.out.println("Список после добавления: " + fruits);

        fruits.add(1, "Груша");
        System.out.println("После вставки 'Груша' на позицию 1: " + fruits);
        String item = fruits.get(2);
        System.out.println("Элемент с индексом 2: " + item);
        fruits.set(0, "Киви");
        System.out.println("После замены 0-го элемента на 'Киви': " + fruits);

        fruits.remove("Апельсин");
        fruits.remove(1);
        System.out.println("После удаления 'Апельсин' и элемента с индексом 1: " + fruits);
        if (fruits.contains("Киви")) {
            System.out.println("Список содержит 'Киви'");
        }

        System.out.print("Элементы списка: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println("\nРазмер списка: " + fruits.size());
    }
}