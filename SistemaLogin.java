import java.util.Scanner;

public class SistemaLogin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        System.out.println("=== Sistema de Login ===");

        System.out.print("Digite o usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();

        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {

            System.out.println("Login realizado com sucesso");

        } else {

            System.out.println("Usuario ou senha incorretos");
        }

        sc.close();
    }
} 
    

