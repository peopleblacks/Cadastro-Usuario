import java.util.Scanner;
import java.util.ArrayList;

public class cadastroUsuario{

public static void main (String[] args){

    Scanner entrada = new Scanner(System.in);

    ArrayList<String> emailCadastro = new ArrayList<>();
    ArrayList<String> senhaCadastro = new ArrayList<>();

System.out.println("Essa é página de cadastro de usuário do nosso site, informe e-mail e senha compativeis para realizr o cadastro ");

System.out.println("O e-mail deve conter .com.br e @gmail/@outlook/@hotmail, para ser considerado válido. Insir o e-mail");

String email1 = entrada.nextLine().trim().toLowerCase();

do{

System.out.println("O e-mail inserido não atende as expecificações requeridas");

email1 = entrada.nextLine().trim().toLowerCase();

}while (!((email1.contains("@gmail") || email1.contains("@outlook") || email1.contains("@hotmail")) && (email1.contains(".com.br") || email1.contains(".com"))));


System.out.println("Agora deve-se inserie a senha, ela deve conter 8 ou mais caracteres tendo obrigtóriment que conter letrs e números");

String senha1 = entrada.nextLine().trim().toLowerCase();

do{

System.out.println("A senha inserido não atende as expecificações requeridas");

senha1 = entrada.nextLine().trim().toLowerCase();


} while (senha1.)
















}








}