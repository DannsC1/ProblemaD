public class HeliconController {

    public int calcular(Sequencia s) {
        int n = s.valores.length;
        int max = Integer.MIN_VALUE;

        for (int k = 1; k <= n / 2; k++) {
            for (int i = 0; i < n; i++) {
                int soma = 0;
                for (int j = i; j < n; j += k) {
                    soma += s.valores[j];
                    if (soma > max) max = soma;
                }
            }
        }

        return max;
    }
}
