package lancamento;

import java.util.Scanner;

public class LancamentoDeFoguete {
 public static void main(String[] args) {
	//ENTRADAS
	 double velocidade, tempo, calculo;
	 Scanner Speedwagon = new Scanner(System.in);
	 //FIM DAS ENTRADAS
	 
	 //PROCESSAMENTO
	 
	 System.out.println ("Informe a velocidade do foguete:");
	 velocidade = Speedwagon.nextDouble();
	 
	 System.out.println ("Informe o tempo de duração do seu lançamento:");
	 tempo = Speedwagon.nextDouble();
	 Speedwagon.close();
	 calculo = velocidade*tempo;
	 
	 //FIM DO PROCESSAMENTO
	 
	 //SAIDA
	 
	 System.out.println ("Aqui está o seu cálculo, a distância, em metros, percorrida pelo seu foguete foi de:");
	 System.out.println(+calculo + " metros");
	 
	 //FIM DA SAIDA
	 
}
}
