
package programa;

import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;


public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		// formatador ano/mes/dia hora:minuto:segundo:nanosegundos
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		        
		LocalDateTime momento1 = LocalDateTime.parse("08/10/2011 12:23:05.200", formatador);

		LocalDateTime momento2 = LocalDateTime.parse("19/04/2023 17:42:37.543", formatador);
		        
		Period diferenca = Period.between(momento1.toLocalDate(), momento2.toLocalDate());
				

		System.out.println(momento1);
		System.out.println(momento2);
		                
		System.out.println(diferenca);

		System.out.println(diferenca.getYears());
		System.out.println(diferenca.getMonths());
		System.out.println(diferenca.getDays());

		System.out.println("--------------------------");
		// Your code here
		long endTime = System.nanoTime(); // total time in nanoseconds
		long duration = (endTime - startTime);

		// milliseconds
		System.out.print("tempo execução em ns: ");
		System.out.println(duration);
	}

}

/*
2011-10-08T12:23:05.200
2023-04-19T17:42:37.543
P11Y6M11D
11
6
11
--------------------------
tempo execução em ns: 17559488












// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
