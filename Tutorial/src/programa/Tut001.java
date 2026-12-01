
package programa;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class Tut001 {
	
	

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//
		// formatador ano/mes/dia hora:minuto:segundo:nanosegundos
		DateTimeFormatter formatador = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);

		// utc
		Instant agoraUtc = Instant.now();
				
		System.out.println(agoraUtc);
		System.out.println(formatador.format(agoraUtc));
		
		
		LocalDateTime momento1 = 
				LocalDateTime.parse("16/10/2023 12:23:05.200", formatador);

		System.out.println(momento1);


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
2026-12-01T00:06:08.919813838Z
01/12/2026 00:06:08.919
2023-10-16T12:23:05.200
--------------------------
tempo execução em ns: 18350102








static String imprimir(List<Produto> ps) {
		StringBuilder sb = new StringBuilder();
		
		for(Produto cada : ps) {
			sb.append(cada);
			sb.append("\n");
		}
		return sb.toString();
	}


//
		List<Produto> produtos = new ArrayList<>();
		
		produtos.add(new Produto("Pendrive", 21.00, 50));
		produtos.add(new Produto("Teclado", 32.00, 40));
		produtos.add(new Produto("Hub USB", 25.00, 14));
		produtos.add(new Produto("Mouse", 18.00, 80));
		
        System.out.println(imprimir(produtos));
        
        // ordenar preco decrescente
        Collections.sort(produtos);
        
        System.out.println(imprimir(produtos));


// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
