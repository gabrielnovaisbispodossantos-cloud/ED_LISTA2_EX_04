package controller;

public class metodos {
 public metodos () {
	 super();
	 }
      public int fDuplo(int n){
  // Validação
      if(n <= 0 || n % 2 == 0){
        return -1; // indica erro
        }
  // Caso base da recursão
     if(n == 1){
      return 1;
  }
     else{
     return n * fDuplo(n - 2);
  }
 }
}

