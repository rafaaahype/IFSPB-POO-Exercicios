package Semana07;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AcessoArray {
    public static void main(String[] args) {
        int[] numeros = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite 5 números inteiros:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                numeros[i] = scanner.nextInt();
            }

            System.out.print("\nDigite o índice que deseja acessar (0 a 4): ");
            int indice = scanner.nextInt();

            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Índice inválido! Escolha um valor entre 0 e 4.");
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida! Digite apenas números inteiros.");
        }
    }
}

