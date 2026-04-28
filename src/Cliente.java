import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.Buffer;
import java.util.Scanner;

public class Cliente {
    public static  void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o ip: ");
        String ip = scan.nextLine();
        System.out.println("Digite a porta: ");
        int porta = scan.nextInt();
        scan.nextLine();
        try(Socket socket = new Socket(ip,porta);
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))){
            boolean continuar = true;
            while (continuar) {
                Json json = new  Json();
                System.out.println("Digite o que deseja enviar \n" +
                        "1 - Login\n"+
                        "2 - Logout \n"+
                        "3 - Cadastra usuario\n"+
                        "4 - Consulta usuario \n"+
                        "5 - Atualiza usuario\n"+
                        "6 - Deletar usuario");
                int escolha = scan.nextInt();
                scan.nextLine();

                String nome;
                String usuario;
                String login;
                int senha;
                String token;
                switch (escolha){
                    case 1:
                        System.out.println("Digite o login");
                        login = scan.nextLine();
                        System.out.println("Digite a senha");
                        senha = scan.nextInt();
                        scan.nextLine();
                        json.addchave("op","login");
                        json.addchave("login", login);
                        json.addchave("senha", String.valueOf(senha));
                        break;
                    case 2:
                        System.out.println("Digite o usuario");
                        token = scan.nextLine();
                        token = String.format("usr_%s", token);
                        json.addchave("op","logout");
                        json.addchave("token", token);
                        break;
                    case 3:
                        System.out.println("Digite o nome");
                        nome = scan.nextLine();
                        System.out.println("Digite o usuario");
                        usuario = scan.nextLine();
                        System.out.println("Digite a senha");
                        senha = scan.nextInt();
                        scan.nextLine();
                        json.addchave("op","cadastrarUsuario");
                        json.addchave("nome",nome);
                        json.addchave("usuario",usuario);
                        json.addchave("senha",String.valueOf(senha));
                        break;
                    case 4:
                        System.out.println("Digite o usuario");
                        token = scan.nextLine();
                        token = String.format("usr_%s", token);
                        json.addchave("op","consultarUsuario");
                        json.addchave("token", token);
                        break;
                    case 5:
                        System.out.println("Digite o usuario");
                        token = scan.nextLine();
                        token = String.format("usr_%s", token);
                        System.out.println("Digite o nome");
                        nome = scan.nextLine();
                        System.out.println("Digite a senha");
                        senha = scan.nextInt();
                        scan.nextLine();
                        json.addchave("op","atualizarUsuario");
                        json.addchave("token", token);
                        json.addchave("nome",nome);
                        json.addchave("senha",String.valueOf(senha));
                        break;
                    case 6:
                        System.out.println("Digite o usuario");
                        token = scan.nextLine();
                        token = String.format("usr_%s", token);
                        json.addchave("op","deletarUsuario");
                        json.addchave("token", token);
                        break;
                    default:
                        continuar = false;
                        continue;
                }
                System.out.println("");
                out.println(json.build());
                String resposta = in.readLine();
                if (resposta != null){
                    System.out.println("Resposta do servidor: " + resposta + "\n");
                }else System.out.println("Sem respsota do servidor \n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
