package controller;
import util.pilha;

public class ConverteController {

	 public String decToBin(int decimal) {
		 
		 if (decimal == 0) {
			 return "0";
		 }
		 
		 pilha pilha = new pilha();
		 return decToBinRec(decimal, pilha);
	 }
		 
		 private String decToBinRec(int decimal, pilha pilha) {
			 if (decimal == 0) {
				 return desmontapop(pilha);
			 }
			 
			 pilha.push (decimal % 2);
			 return decToBinRec(decimal / 2, pilha);
		 }
	 

	 private String desmontapop(pilha pilha) {
		 
		 StringBuilder str = new StringBuilder();
		
		 while (!pilha.pilhaVazia()) {
			 str.append(pilha.pop());
		 }
		 
		 return  str.toString();
		 
	 }
}
