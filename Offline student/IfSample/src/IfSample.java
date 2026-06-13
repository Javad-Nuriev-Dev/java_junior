/*
Демонстрация работы оператора if.
Назовите этот файл IfSample.java.
 */
class IfSample {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        if (x < y) {
            System.out.println("Значение x меньше y");
            x *= 2;
        }

        if (x == y) {
            System.out.println("Теперь значение x равно y");
            x *= 2;
        }

        if (x > y) {
            System.out.println("Теперь значение x больше y");
        }
        // Здесь ничего не отобразиться
        if (x == y) {
            System.out.println("Этот вывод вы не увидите");
        }
    }
}