//Calcula pontuação de uma palavra
import java.util.Scanner;

public class praticas {
    static int calculaPontuacao(String palavra) {
        int pontos = 0;
        String maiusculo = palavra.toUpperCase();

        for (int i = 0; i < maiusculo.length(); i++) {
            if (maiusculo.charAt(i) == 'A' || maiusculo.charAt(i) == 'E' || maiusculo.charAt(i) == 'I'
                    || maiusculo.charAt(i) == 'O' || maiusculo.charAt(i) == 'U' || maiusculo.charAt(i) == 'L'
                    || maiusculo.charAt(i) == 'N' || maiusculo.charAt(i) == 'R'
                    || maiusculo.charAt(i) == 'S' || maiusculo.charAt(i) == 'T') {

                pontos += 1;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            } else if (maiusculo.charAt(i) == 'D' || maiusculo.charAt(i) == 'G') {
                pontos += 2;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            } else if (maiusculo.charAt(i) == 'B' || maiusculo.charAt(i) == 'C' || maiusculo.charAt(i) == 'M'
                    || maiusculo.charAt(i) == 'P') {
                pontos += 3;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            } else if (maiusculo.charAt(i) == 'F' || maiusculo.charAt(i) == 'H' || maiusculo.charAt(i) == 'V'
                    || maiusculo.charAt(i) == 'W' || maiusculo.charAt(i) == 'Y') {
                pontos += 4;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            }else if(maiusculo.charAt(i) == 'K'){
                pontos += 5;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            }else if(maiusculo.charAt(i) == 'J' || maiusculo.charAt(i) == 'X'){
                pontos += 8;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);

            }else if(maiusculo.charAt(i) == 'Q' || maiusculo.charAt(i) == 'Z'){
                pontos += 10;
                System.out.println("Pontos para " + maiusculo.charAt(i) + ": " + pontos);
            }
        }

        return pontos;
    }

    public static void main(String[] args) {
        String palavra;

        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        palavra = teclado.nextLine();

        int pontuacao = calculaPontuacao(palavra);

        System.out.println("Pontuação da palavra '" + palavra + " é: " + pontuacao);

        teclado.close();

    }

}
