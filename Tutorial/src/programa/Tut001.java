
package programa;

import java.time.LocalDateTime;

public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		
		LocalDateTime agora = LocalDateTime.now();

		System.out.println(agora);
		
		// milisegundos, nanosegundos
		System.out.println(agora.getNano()/1000000);
		System.out.println(agora.getNano());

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
2026-11-28T21:29:15.370362686
370
370362686
--------------------------
tempo execução em ns: 29654109






// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
