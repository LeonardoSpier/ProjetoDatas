package pack1;

import java.util.Calendar;
import java.text.DateFormat;
import java.util.Date;

public class Principal {
	
	public static void main(String[] args) {
//		1 - Construir um programa para mostrar a data do sistema escrita por extenso usando as classes discutidas e testando as demais formas, 
//		como por exemplo: 
//		Hoje é quinta-feira, dia 19 de março de 2026 e agora são 20 horas e 32 minutos.
//		Deve ser construída uma classe e um método para retornar a data nesse formato.
	
	DateFormat df4 = DateFormat.getDateInstance(DateFormat.FULL);
	
	Date data1= new Date();
		
	System.out.println("Data formato 4 = "+df4.format(data1));
	
	
//	Calendar hoje = Calendar.getInstance();
//	
//	int dia = hoje.get(Calendar.DAY_OF_MONTH);
//	int mes = hoje.get(Calendar.MONTH);
//	int ano = hoje.get(Calendar.YEAR);
//	
//	mes++; // o mês começa em 0 - janeiro		
//	
//	String data = dia + "/" + mes + "/" + ano;
//	System.out.println("A data de hoje é : " + data);
//
//	int hora = hoje.get(Calendar.HOUR_OF_DAY);
//	int minutos = hoje.get(Calendar.MINUTE);
//	
//	String agora = hora + ":" + minutos;
//	System.out.println("Agora: " + agora);
//	// ou então
//	System.out.printf("Hoje é dia %d/%d/%d e agora são %d horas e %d minutos", dia, mes, ano, hora, minutos );
	
	
	}
}
