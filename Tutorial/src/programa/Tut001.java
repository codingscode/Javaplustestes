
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
		int x = 1;
		int index = 0;
		if(n % 2 == 0 && n % 3 == 0){
			divs[0] = n;
			divs[1] = n/2;
			divs[2] = n/3;
			index += 3;
			
			while(index<tam) {
				if(n%x==0) {
					divs[index] = x;
					index += 1;
				}
				x +=1;
			}
			return divs;
		}
		else {
			divs[0] = n;
			divs[1] = n/2;
			index += 2;
			
			while(index<tam) {
				if(n%x==0) {
					divs[index] = x;
					index += 1;
				}
				x +=1;
			}
		}
		return divs;
	}
	

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//5
		StringBuilder sb = new StringBuilder();
				
		int numero = 16;

		System.out.println(Arrays.toString(divisores(numero)));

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
6
--------------------------
tempo execução em ns: 394493




18,9,6,3,2,1



// formatador dia/mes/ano hora:minuto:segundo:nanosegundos
//DateTimeFormatter formatadorGmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
//DateTimeFormatter formatadorLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
        
//DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
		




 
 
*/
