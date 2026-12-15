
package programa;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;


public class Tut001 {
	
	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		
		// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
        //DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
        //DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		
		ZoneOffset offsetMenos3 = ZoneOffset.of("-03:00");
				
		OffsetDateTime agoraMenos3 = OffsetDateTime.now(offsetMenos3);
		
		OffsetDateTime agoraUtc = OffsetDateTime.now(ZoneOffset.UTC);
		
		
		System.out.println(offsetMenos3);
		
		System.out.println(agoraMenos3);
		
		System.out.println(agoraUtc);

		
		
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
-03:00
2026-12-11T22:21:41.718196815-03:00
2026-12-12T01:21:41.718303126Z
--------------------------
tempo execução em ns: 13847066



sdsd




// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
