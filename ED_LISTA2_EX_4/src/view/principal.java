package view;
import controller.metodos;
import javax.swing.*;
public class principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número ímpar positivo:"));

			  metodos c = new metodos();

			  int resultado = c.fDuplo(n);

			  if(resultado == -1)
			  {
			   JOptionPane.showMessageDialog(null,"Número inválido! Digite ímpar positivo.");
			  }
			  else
			  {
			   JOptionPane.showMessageDialog(null,"Fatorial Duplo: " + resultado);
			  }
	}

}
