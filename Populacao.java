public class Populacao {
    public static void main(String[] args) {
        double populacao_A = 80000;
        double populacao_B = 200000;
        double taxa_A = 0.03;
        double taxa_B = 0.015;
        int anos = 0;

        while (populacao_A < populacao_B) {
            populacao_A += populacao_A * taxa_A;
            populacao_B += populacao_B * taxa_B;
            anos++;
        }

        System.out.println("Serão necessários " + anos + " anos para que a população do país A ultrapasse ou iguale a população do país B.");
    }
}