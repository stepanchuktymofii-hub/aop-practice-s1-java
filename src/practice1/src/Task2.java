public class Task2 {
    public static int countOdds(int low, int high) {
        if (low % 2 == 0 && high % 2 == 0) {
            return (high - low) / 2;
        } else {
            return (high - low) / 2 + 1;
        }
    }

    // Точка входу для перевірки коду локально
    public static void main(String[] args) {
        System.out.println(countOdds(3, 7));  // Очікується 3
        System.out.println(countOdds(8, 10)); // Очікується 1
    }
}
