
package programa;

import java.util.Arrays;

public class Tut001 {
	
	
	static int[] divisores(int n) {
		int tam = 0;
		if(n % 2 == 0 && n % 3 == 0){
			for(int i=1; i<=n/3;i++) {
				if(n%i==0) {
					tam += 1;
				}
			}
			tam += 2;
		}
		else {
			for(int i=1; i<=n/2;i++) {
				if(n%i==0) {
					tam += 1;
				}
			}
			tam += 1;
		}
		int[] divs = new int[tam];
		int index = 0;
		if(n % 2 == 0 && n % 3 == 0){
			divs[0] = n;
			divs[1] = n/2;
			divs[2] = n/3;
			index += 3;
			
			for(int i=1;i<n/3;i++) {
				if(n%i==0){
					divs[index] = i;
					index += 1;
				}
			}
			
			return divs;
		}
		divs[0] = n;
		index += 1;
			
		for(int i=1;i<=n/2;i++) {
			if(n%i==0){
				divs[index] = i;
				index += 1;
			}
		}
		return divs;
	}
	
	static boolean e_primo(int n) {
		int cont = 0;
		if(n == 1) return false;
		
		for(int i=1;i<=n/2;i++) {
			if(n%i==0){
				cont += 1;
			}
			if(cont > 1) return false; 
		}
		return true;
	}
	
	static int[] primos(int n) {
		int tam = 0;
		int[] divs = divisores(n);
		
		for(int cada : divs) {
			if(e_primo(cada)) {
				tam += 1;
			}
		}
		
		int[] prms = new int[tam];
		int index = 0;
		for(int cada : divs) {
			if(e_primo(cada)) {
				prms[index] = cada;
				index += 1;
			}
		}
		
		return prms;
	}

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//5
		StringBuilder sb = new StringBuilder();
				
		int numero = 7;

		//System.out.println(Arrays.toString(divisores(numero)));
		
		//System.out.println(e_primo(2));
		
		//System.out.println(Arrays.toString(primos(9)));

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
