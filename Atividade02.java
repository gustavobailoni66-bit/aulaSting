package aulasString;

public class Atividade02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // Frase informada
        String frase = "Pedro Pescava Peixes no Píer.";
        
        // Separando a frase em palavras
        String[] palavras = frase.split(" ");
        
        // A palavra "Peixes" está na posição 2
        String palavraDesejada = palavras[2];
        
        // Exibindo a palavra
        System.out.println("Palavra encontrada: " + palavraDesejada);
   
	}

}
