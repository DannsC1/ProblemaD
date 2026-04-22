import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = sc.nextInt();
        }

        Sequencia s = new Sequencia(v);
        HeliconController controller = new HeliconController();

        System.out.println(controller.calcular(s));
    }
}
