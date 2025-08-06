public class tarefa_controleDeFluxo {
    public static void main(String[] args) {
        operacaoCalculoMedia();
	}

	private static void operacaoCalculoMedia() {
		System.out.println("**** operacaoCalculoMedia ****");
		
		int nota1 = 0;
		int nota2 = 0;
		int nota3 = 0;
		int nota4 = 0;
		
		int media = (nota1 + nota2 + nota3 + nota4)/4;
		
        
        if(media >= 7) {
            System.out.println("Media: " + media + " - Aprovado");
        } else if (media >= 5) {
            System.out.println("Media: " + media + " - Recuperação");
        } else if (media < 5) {
            System.out.println("Media: " + media + " - Reprovado");
        }
	}
}

