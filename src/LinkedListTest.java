import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        System.out.println("\n========== Тестирование LinkedList ==========");
        LinkedList<String> cities = new LinkedList<>();
        cities.add("Москва");
        cities.add("Санкт-Петербург");

        cities.addFirst("Новосибирск");
        cities.addLast("Казань");
        System.out.println("Список городов: " + cities);

        System.out.println("Первый город: " + cities.getFirst());
        System.out.println("Последний город: " + cities.getLast());
        cities.removeFirst();
        cities.removeLast();
        System.out.println("После удаления первого и последнего: " + cities);
        cities.offer("Екатеринбург");
        System.out.println("Peek (посмотреть первый): " + cities.peek());
        System.out.println("Poll (достать и удалить первый): " + cities.poll());
        System.out.println("Итоговый список: " + cities);
    }
}