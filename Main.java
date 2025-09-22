import java.util.ArrayList;
import java.util.List;

public class Main {


    public static void main(String[] args) {
        compare(1);
        compare(2);
        compare(5);
        compare(15);
    }

    public static void compare(int day) {
        System.out.println("=== Day " + day + " ===");
        int[] startNumbers = {21, 1, 20, 23};
        int iterative = chooseHobbyIterative(startNumbers, day);
        int recursive = chooseHobbyRecursive(startNumbers, day); //
        System.out.println("Iterative = " + iterative + " | Recursive = " + recursive);
        System.out.println(); //
    }

    public static int chooseHobbyRecursive(int[] startNumbers, int day) {
        // day означает количество дней после начальных 4
        // Например: day=0 -> вернуть день 3 (последний начальный)
        // day=1 -> вычислить день 4, day=2 -> день 5, etc.

        // Базовые случаи: возвращаем начальные значения
        if (day == 0) return startNumbers[3]; // день 3
        if (day == -1) return startNumbers[2]; // день 2
        if (day == -2) return startNumbers[1]; // день 1
        if (day == -3) return startNumbers[0]; // день 0

        // Рекурсивно вычисляем предыдущие значения
        int prev = chooseHobbyRecursive(startNumbers, day - 1);
        int prePrePrev = chooseHobbyRecursive(startNumbers, day - 3);

        // Вычисляем результат по формуле
        return (prev * prePrePrev) % 10 + 1; //реккурентное соотношение
    }

    public static int chooseHobbyIterative(int[] startNumbers, int day) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(startNumbers[0]);
        numbers.add(startNumbers[1]);
        numbers.add(startNumbers[2]);
        numbers.add(startNumbers[3]);

        for (int d = 0; d < day; d++) {
            int index = d + 4; // индексы дней в массиве сдвинуты на 4
            int prev = numbers.get(index - 1); // предыдущее значение
            int prePrePrev = numbers.get(index - 3); // пре-пре-предыдущее значение
            numbers.add((prev * prePrePrev) % 10 + 1); //реккурентное соотношение
        }

        return numbers.get(numbers.size() - 1);
    }
}
