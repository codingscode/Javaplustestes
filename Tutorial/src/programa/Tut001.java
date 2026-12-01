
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

		DateTimeFormatter formatador2 = 
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");//.withZone(ZoneOffset.UTC);

				
		//  Usando um fuso horário específico (Recomendado)
		LocalDateTime b = LocalDateTime.parse("12/08/2022 14:52:13.567", formatador);
		Instant c = b.atZone(ZoneId.of("America/Sao_Paulo")).toInstant();

		System.out.println(b);
		System.out.println(c);
		
		System.out.println("*********************");
		
		//  Assumindo que o LocalDateTime já está em UTC
		LocalDateTime b1 = LocalDateTime.parse("12/08/2022 14:52:13.567", formatador2);
		Instant c1 = b.toInstant(ZoneOffset.UTC);
		
		System.out.println(b1);
		System.out.println(c1);
		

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
2022-08-12T14:52:13.567
2022-08-12T17:52:13.567Z
*********************
2022-08-12T14:52:13.567
2022-08-12T14:52:13.567Z
--------------------------
tempo execução em ns: 36202242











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
