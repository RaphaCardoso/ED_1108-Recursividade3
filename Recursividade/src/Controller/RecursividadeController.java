package Controller;

public class RecursividadeController {

	public RecursividadeController() {
		super();	
	}
	
	//Fatorial
	public int fatorial (int numero) {
		  
		 // Ponto de parada: quando o número recebido sendo decrementado chegar a 0
	  if(numero == 0 ) {
	  
	  return 1;
	  
	  } else {
		  
		  // n! = n * ( n - 1 )!
		  
		  return  numero * fatorial(numero - 1);
		  
		  }
	  
	}
	
}
