public class Main {
    public static void main(String[] args) {
        MyBox<Integer> first = new MyBox<>();
        System.out.println("Коробка пустая: " + first.isEmpty());

        first.add(10);
        System.out.println("Число в коробке: " + first.get());
        System.out.println("Коробка пустая: " + first.isEmpty());

        MyBox<Integer> second = new MyBox<>();
        second.add(25);
        System.out.println("Второе число: " + second.get());
        System.out.println("Максимум: " + MyBox.findMax(first, second));

        MyBox<String> text = new MyBox<>();
        text.add("Java");
        System.out.println("Строка в коробке: " + text.get());

        MyBox<Double> number = new MyBox<>();
        number.add(3.5);
        System.out.println("Дробное число в коробке: " + number.get());

        Integer[] numbers = {1, 2, 3};
        String[] words = {"Java", "Hello", "World"};
        Double[] values = {1.5, 2.5, 3.5};

        System.out.print("Целые числа: ");
        MyBox.printArray(numbers);
        System.out.print("Строки: ");
        MyBox.printArray(words);
        System.out.print("Дробные числа: ");
        MyBox.printArray(values);
    }
}
