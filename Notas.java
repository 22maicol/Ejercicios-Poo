public class Notas {
    public static void main(String[] args) {
        int[] notas = {55, 100, 65, 80, 70};

        int mayor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }

        System.out.println("La nota más alta es: " + mayor);
    }
}