public class Task1 {
    public static int smallestEvenMultiple(int n) {
        if (n % 2 == 0) {
            return n;
        } else {
            return n * 2;
        }
    }

    // Точка входу для перевірки коду локально
    public static void main(String[] args) {
        System.out.println(smallestEvenMultiple(5)); // Очікується 10
        System.out.println(smallestEvenMultiple(6)); // Очікується 6
    }
}
