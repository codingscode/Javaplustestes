
package programa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tut001 {
	
	static String imprimir(List<Produto> ps) {
		StringBuilder sb = new StringBuilder();
		
		for(Produto cada : ps) {
			sb.append(cada);
			sb.append("\n");
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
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
















// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
