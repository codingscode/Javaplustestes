
package programa;

import java.time.LocalDateTime;

public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		
		LocalDateTime agora = LocalDateTime.now();

		System.out.println(agora);
		
		// milisegundos desde 1/1/1970
		System.out.println(System.currentTimeMillis());
		
		// anos desde 1/1/1970
		System.out.println(System.currentTimeMillis()/(1000*60*60*24*365.25));

		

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
2026-11-28T21:34:06.626139528
1795912446626
56.90903131499227
--------------------------
tempo execução em ns: 30772174








// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
