import java.util.Scanner;
/* O algoritmo lê a quantidade de alunos e de disciplinas, o nome dos alunos, calcula a média geral, a média individual e os alunos reprovados e aprovados*/
	public class Turma {
		public static void main(String[] args) {
			Scanner entrada = new Scanner(System.in);
			int QuantidadeAlunos, QuantidadeDisciplinas, aprovados = 0, reprovados = 0;
			int disciplina, aluno;
			double mediaGeral, somaNotas = 0, somaMedias = 0;
			String[] nomes;
			double[][] notas;
			double[] medias;
			
			System.out.println("Quantidade de alunos: ");
			QuantidadeAlunos = entrada.nextInt();
			
			System.out.println("Quantidade de disciplinas: ");
			QuantidadeDisciplinas = entrada.nextInt();
			entrada.nextLine();
			
			nomes = new String[QuantidadeAlunos];
			notas = new double[QuantidadeAlunos][QuantidadeDisciplinas];
			medias = new double[QuantidadeAlunos];
	
		for (aluno = 0; aluno < QuantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Nome do aluno " + (aluno + 1) +": ");
			nomes[aluno] = entrada.nextLine();

			
		for (disciplina = 0; disciplina < QuantidadeDisciplinas; disciplina = disciplina + 1) {
			System.out.println("Nota da disciplina " + (disciplina + 1) + " para " + nomes[aluno] + ": ");
			notas[aluno][disciplina] = entrada.nextInt();
			somaNotas = somaNotas + notas[aluno][disciplina];
		}
			
			if (medias[aluno] >= 6.0) {
				aprovados = aprovados + 1;
			} else {
				reprovados = reprovados + 1;
			}
			entrada.nextLine();
		}
		mediaGeral = somaMedias / QuantidadeAlunos;
			
		System.out.println("\n==== RELATÓRIO DA TURMA ====");
		for (aluno = 0; aluno < QuantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Aluno: " + nomes[aluno]);
		
		for (disciplina = 0; disciplina < QuantidadeDisciplinas; disciplina = disciplina + 1) {
			System.out.println("Disciplina " + (disciplina + 1) + ": " + notas[aluno][disciplina]);
		}
			System.out.println("Média individual: " + medias[aluno]);
		}
		
		System.out.println("Média geral da turma: " + mediaGeral);
		System.out.println("Alunos com média igual ou superior a 6,0: " + aprovados);
		System.out.println("Alunos com média inferior a 6,0: " + reprovados);
	}
}

