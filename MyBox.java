public class MyBox<T extends Comparable<T>> implements Comparable<MyBox<T>> {
    private T item;

    public void add(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public static <T> void printArray(T[] array) {
        for (T value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    @Override
    public int compareTo(MyBox<T> other) {
        if (isEmpty() || other.isEmpty()) {
            throw new IllegalStateException("Нельзя сравнивать пустые коробки");
        }
        return item.compareTo(other.item);
    }

    public static <T extends Comparable<T>> T findMax(MyBox<T> first, MyBox<T> second) {
        if (first.compareTo(second) >= 0) {
            return first.get();
        }
        return second.get();
    }
}
