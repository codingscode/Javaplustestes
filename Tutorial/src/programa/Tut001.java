
package programa;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		// formatador ano/mes/dia hora:minuto:segundo:nanosegundos
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		        
		LocalDateTime momento1 = LocalDateTime.parse("16/10/2023 12:23:05.200", formatador);

		LocalDateTime momento2 = LocalDateTime.parse("17/10/2023 17:42:37.543", formatador);
		        
		Duration diferenca = Duration.between(momento1, momento2);
				

		System.out.println(momento1.format(formatador));
		System.out.println(momento2.format(formatador));
		                
		System.out.println(diferenca);
				
		System.out.println(diferenca.toHours());
		System.out.println(diferenca.toMinutesPart());
		System.out.println(diferenca.toSecondsPart());
		System.out.println(diferenca.toMillisPart());
		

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
2023/10/16 12:23:05.200
2023/10/17 17:42:37.543
PT29H19M32.343S
29
19
32
343
--------------------------
tempo execução em ns: 17547554











// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
