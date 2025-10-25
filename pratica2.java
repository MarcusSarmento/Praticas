//Calcula diferenca entre quadrado da soma e soma dos quadrados

public class pratica2 {
    static float calculaDiferenca() {
        float result = 0;

        float quadradoSoma = (float) (Math.pow((1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9 + 10), 2));
        float somaQuadrado = (float) (Math.pow(1, 2) + Math.pow(2, 2) + Math.pow(3, 2) + Math.pow(4, 2) + Math.pow(5, 2)
                + Math.pow(6, 2) + Math.pow(7, 2) + Math.pow(8, 2) + Math.pow(9, 2) + Math.pow(10, 2));

        result = quadradoSoma - somaQuadrado;
        return result;
    }

    public static void main(String[] args) {
        float resultado = calculaDiferenca();

        System.out.println("Resultado: " + resultado);
    }
}
