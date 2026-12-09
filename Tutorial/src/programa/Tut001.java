
package programa;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;


public class Tut001 {
	
	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		// formatador ano/mes/dia hora:minuto:segundo:nanosegundos
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);

				
		LocalDateTime b = LocalDateTime.now();
		Instant c = b.atZone(ZoneId.systemDefault()).toInstant();

		System.out.println(b);
		System.out.println(c);
		
		System.out.println("*********************");
		
		LocalDateTime algo = 
				LocalDateTime.parse("12/08/2022 14:52:13.345", formatador);
		Instant convertido = algo.atZone(ZoneId.systemDefault()).toInstant();
		
		System.out.println(algo);
		System.out.println(convertido);		
		
		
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
2026-12-09T19:45:38.285816480
2026-12-09T22:45:38.285816480Z
*********************
2022-08-12T14:52:13.345
2022-08-12T17:52:13.345Z
--------------------------
tempo execução em ns: 43383007











// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
