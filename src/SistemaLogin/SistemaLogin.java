package SistemaLogin;

import java.util.Scanner;

public class SistemaLogin {
	
	
	public static  void  main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		
		String usuarioCorreto = "Kevin2026";
		String senhaCorreta = "12345";
		
		
		System.out.println("===SISTEMA DE LOGIN===");
		
		
		System.out.print("Digite o usuario:");
		String usuario =  scanner.nextLine();
		
		System.out.println("Digite a senha:");
		String senha =  scanner.nextLine();
		
		if(usuario.isEmpty()) {
			
			System.out.println("Erro:Campo usuario  obrigatorio");
				
		}
		else if(senha.isEmpty()) {
			
			System.out.println("Erro:Campo senha obrigatorio");
		}
		else if (usuario.equals(usuarioCorreto)  && senha.equals(senhaCorreta)) {
			
			System.out.println("Login Realizado com Sucesso!");
		}
		else {
			System.out.println("Usuario ou senha inválida.");
		}
		
		
		scanner.close();
		
	}
	
}
