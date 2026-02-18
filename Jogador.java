package lancamento;

import java.util.Scanner;

public class Jogador {
	public static void main(String[] args) {
		//ENTRADAS
		double finalizacao, gols, calculo, eficiencia;
		Scanner Chuteira = new Scanner (System.in);
		//FIM DAS ENTRADAS
		
		//PROCESSAMENTO
		System.out.println("Informe o número de finalizações:");
		finalizacao = Chuteira.nextDouble();
		
		System.out.println("Informe o número de gols:");
		gols = Chuteira.nextDouble();
		Chuteira.close();
		calculo = gols / finalizacao;
		eficiencia = calculo * 100;
		//Ou eficiencia = ((gols/finalizacao)*100)
		
		//FIM DO PROCESSAMENTO
		
		//SAIDA
		System.out.println("A eficiencia do seu jogador é:");
		System.out.println(+eficiencia + " %");
		
		//FIM DA SAIDA
		
	}

}
