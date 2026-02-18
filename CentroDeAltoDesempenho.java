package lancamento;

import java.util.Scanner;

public class CentroDeAltoDesempenho {
public static void main(String[] args) {
	//ENTRADAS
	double equipamentos, uniforme, tecnologia, investidores, investimento, cota;
    Scanner Melao = new Scanner (System.in);
    
    //FIM DAS ENTRADAS
    
    //PROCESSAMENTO
    
    System.out.println("Informe o número de investidores:");
    investidores = Melao.nextDouble();
    
   System.out.println("Informe o valor em equipamentos:");
   equipamentos = Melao.nextDouble();
   
   System.out.println("Informe o valor em unifomres");
   uniforme = Melao.nextDouble();
   
   System.out.println("Informe o valor em tecnologia");
   tecnologia = Melao.nextDouble();
   Melao.close();
   
   investimento = (equipamentos+uniforme+tecnologia);
   cota = (investimento/investidores);
   //FIM DO PROCESSAMENTO
   
   //SAIDA
   System.out.println("O valor de cota para cada investidor será de:");
   System.out.println(+cota +" R$" );
   //FIM DA SAIDA
}
}
