package br.com.edvalmor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrdenaGenero {
	
	public static void main (String [] args) {
		Scanner leia = new Scanner(System.in);
		
		List<String> masculino = new ArrayList<>();
		List<String> feminino = new ArrayList<>();
		
		System.out.println("Cadastro");
		System.out.println("Digite 1 para terminar\n");
		
		while (true) {
			System.out.println("Nome: ");
			String nome = leia.nextLine();
			
			if (nome.equalsIgnoreCase("1")) {
				break;
			}
			
			System.out.println("Sexo (F/M): ");
			String sexo = leia.nextLine();
			
			
			if (sexo.equalsIgnoreCase("M")) {
				masculino.add(nome);
			} else {
				feminino.add(nome);
			}
		}
		
		System.out.println("Masculino: " + masculino);
		System.out.println("Feminino: " + feminino);
	}

}
