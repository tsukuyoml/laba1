import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        int A = scanner.nextInt();
        int B = scanner.nextInt();

        // Площадь одной панели с двух сторон: A * B * 2
        // Общая площадь всех панелей: N * A * B * 2
        // Так как на 1 м² требуется 1 нанограмм сульфида, то результат равен общей площади
        int result = N * A * B * 2;

        System.out.println(result);

        scanner.close();
    }
}