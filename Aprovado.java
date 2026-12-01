import java.util.Scanner;
/* O algoritmo lê a média dos alunos e conta quantos passaram e quantos reprovaram*/
	public class Aprovado {
		public static void main(String[] args) {
			String disciplina;
			int qtd, i, aprovados, reprovados;
			double soma, media;
			Scanner entrada = new Scanner(System.in);
			
			double[] notas = new double[4];
			soma = 0;
			aprovados = 0;
			reprovados = 0;
			
			System.out.println("informe a quantidade de alunos: ");
			qtd = entrada.nextInt();
			
			System.out.println("Digite a disciplina: ");
			disciplina = entrada.nextLine();
			entrada.nextLine();
	
		for (i = 0; i < qtd; i = i + 1) {
			System.out.println("Digite a média do aluno " + (i + 1) +":");
			notas[i] = entrada.nextDouble();
			soma = soma + notas[i];
			
			if (notas[i] >= 6) {
				aprovados = aprovados + 1;
			} else {
				reprovados = reprovados + 1;
			}
		}
		media = soma / qtd;
			
		for (i = 0; i < qtd; i = i + 1) {
		System.out.println("Média do aluno [" + (i + 1) +"]: "+ notas[i]);
		}
		
		System.out.println("Disciplina: " + disciplina);
		System.out.println("Média geral: " + media);
		System.out.println("Número da aprovados: " + aprovados);
		System.out.println("Número de reprovados: " + reprovados);
	}
}

