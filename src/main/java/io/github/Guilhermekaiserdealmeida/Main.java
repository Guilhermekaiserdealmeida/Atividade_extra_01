package io.github.Guilhermekaiserdealmeida;

public class Main {
    public static void main(String[] args) {

        int[] ListaDeNumeros = {5, 99, 42, 17, 63, 8, 74, 29, 91, 12, 56, 3, 88, 34, 70};
        int tamanho = ListaDeNumeros.length;
        int menor = ListaDeNumeros[0];
        int maior = ListaDeNumeros[0];
        int soma = 0;
        double media;

        for (int i = 1; i < tamanho; i++) {
            if (ListaDeNumeros[i] < menor) {
                menor = ListaDeNumeros[i];
            }
        }

        System.out.println("Menor numero: " + menor);

        for(int i = 1; i < tamanho; i++){
            if (ListaDeNumeros[i] > maior){
                maior = ListaDeNumeros[i];
            }
        }

        System.out.println("Maior numero " + maior);

        for (int i = 0; i < tamanho; i++){
            soma += ListaDeNumeros[i];
        }

        media = (double) soma/tamanho;
        System.out.println("A media e " + media);


        for (int i = 0; i < tamanho - 1; i++) {
            for (int j = 0; j < tamanho - i - 1; j++) {
                if (ListaDeNumeros[j] > ListaDeNumeros[j + 1]) {
                    int temp = ListaDeNumeros[j];
                    ListaDeNumeros[j] = ListaDeNumeros[j + 1];
                    ListaDeNumeros[j + 1] = temp;
                }

            }
        }


        System.out.println("Array ordenado:");
        for (int i = 0; i < tamanho; i++) {
            System.out.println(ListaDeNumeros[i]);
        }


        if (tamanho % 2 == 0 ){
            int medianaA = (tamanho / 2) - 1 ;
            int medianaB = tamanho / 2;

            double mediana = (ListaDeNumeros[medianaB] + ListaDeNumeros[medianaA]) / 2.0;
            System.out.println("a mediana e " + mediana);
        } else {
            int meio = tamanho / 2;
            double mediana = ListaDeNumeros[meio] / 2;
            System.out.println("a mediana e " + mediana);
        }
    }


}