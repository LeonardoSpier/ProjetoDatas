package pack1;

import java.time.LocalDate;
import java.time.Period;


public class AtividadeAniver {
	public static void main(String[] args) {
		contaTempo(03, 05, 2026);

	}
	public static void contaTempo(int dia, int mes, int ano) {
		LocalDate primeiraData = LocalDate.now();
		LocalDate segundaData = LocalDate.of(ano, mes, dia);
		
		Period periodo = Period.between(primeiraData, segundaData);
		
		int dias = periodo.getDays();
		int meses = periodo.getMonths();
		int anos = periodo.getYears();
		
		System.out.println("A diferença é " + anos + " ano(s), " 
				+ meses + " mes(es) e "		
				+ dias + " dia(s). ");
		
	}
}
