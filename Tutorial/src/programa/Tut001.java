
package programa;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
				        
		// formatador ano/mes/dia hora:minuto:segundo:milisegundos
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss.SSS");
		        
		LocalDateTime momento1 = 
				LocalDateTime.parse("2023/10/16 12:23:05.200", formatador);
		LocalDateTime momento2 = 
				LocalDateTime.parse("2023/10/18 08:42:31.580", formatador);
		LocalDateTime momento3 = 
				LocalDateTime.parse("2023/10/16 12:23:05.200", formatador);
		        
		System.out.println(momento1);
				
		System.out.println(momento2);
		        
		// antes
		System.out.println(momento1.isAfter(momento2));
		// depois
		System.out.println(momento1.isBefore(momento2));
		// igual
		System.out.println(momento1.isEqual(momento3));
		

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
2023-10-16T12:23:05.200
2023-10-18T08:42:31.580
false
true
true
--------------------------
tempo execução em ns: 17324117
















// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
