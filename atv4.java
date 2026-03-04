package aulasString;


import java.util.Scanner;

public class atv4 {

public static void main(String[] args) {
// TODO Auto-generated method stub
int posicao;
try (Scanner ler = new Scanner(System.in)) {
System.out.println("Informe uma palavra: ");
String palavra = ler.nextLine();
int tamanho = palavra.length();
System.out.println("O tamanho da palavra é: " + tamanho);
System.out.println("Informe a posição de uma letra na frase menor que " + tamanho + ":");
posicao = ler.nextInt();
char letra = palavra.charAt(posicao);
System.out.println("A letra da posicao informada é: " + letra);
if (palavra.equals("Olá Mundo!")) {
System.out.println("A palavra é igual a olá mundo!");
}
}
}

}