import java.util.Arrays;

public class MyArrayList<E> {

    private Object[] elements;
    private int size = 0;
    private static final int DEFAULT_CAPACITY = 10;
    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
    }
    public void add(E element) {
        if (size == elements.length) {
            increaseCapacity();
        }
        elements[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) elements[index];
    }


    public void remove(int index) {
        checkIndex(index);
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null;
    }

    public int size() {
        return size;
    }

    private void increaseCapacity() {
        int newCapacity = elements.length * 2;
        elements = Arrays.copyOf(elements, newCapacity);
    }


    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for(int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if(i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("\n========== Тестирование MyArrayList ==========");
        MyArrayList<Integer> myNumbers = new MyArrayList<>();

        for(int i = 0; i < 15; i++) {
            myNumbers.add(i * 10);
        }
        System.out.println("Мой список: " + myNumbers);
        System.out.println("Размер: " + myNumbers.size());
        System.out.println("Элемент по индексу 5: " + myNumbers.get(5));
        myNumbers.remove(5);
        System.out.println("После удаления элемента с индексом 5: " + myNumbers);
        System.out.println("Новый размер: " + myNumbers.size());
    }
}