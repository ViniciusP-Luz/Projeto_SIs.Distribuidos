import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.*;
import java.util.Map;

public class Servidor {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Servidor aguardando na porta 8080...");
            UsuariosRepository usuariosRepository = new UsuariosRepository();
            ObjectMapper mapper = new ObjectMapper();
            String atual = "0";

            while (true) {
                try (Socket socket = serverSocket.accept();
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                    String inputLine;
                    while((inputLine = in.readLine()) != null){

                        if (inputLine.trim().isEmpty()) continue;
                        System.out.println("\nRecebido: " + inputLine);
                        Map<String, Object> dados = mapper.readValue(inputLine,Map.class);
                        String op = dados.get("op").toString();
                        String retorno;
                        String nome;
                        String user;
                        String token;
                        int senha;

                        switch (op){
                            case "cadastrarUsuario":
                                if(dados.get("nome") == null)
                                    { System.out.println("Campo nome invalido");out.println("Campo nome invalido");break;}
                                if(dados.get("usuario") == null)
                                    { System.out.println("Campo usuario invalido"); out.println("Campo usuario invalido");break;}
                                nome =  dados.get("nome").toString();
                                user = dados.get("usuario").toString();
                                senha = Integer.parseInt(dados.get("senha").toString());
                                retorno = usuariosRepository.cadastrar(nome,user,senha);
                                out.println(retorno);
                                break;
                            case "consultarUsuario":
                                if(dados.get("token") == null)
                                    { System.out.println("Campo token invalido");out.println("Campo token invalido");break;}
                                token = dados.get("token").toString();
                                retorno = usuariosRepository.consultaUsuario(token,atual);
                                out.println(retorno);
                                break;
                            case "atualizarUsuario":
                                if(dados.get("nome") == null)
                                    { System.out.println("Campo nome invalido");out.println("Campo nome invalido");break;}
                                if(dados.get("token") == null)
                                    { System.out.println("Campo token invalido");out.println("Campo token invalido");break;}
                                if(dados.get("senha") == null)
                                    { System.out.println("Campo senha invalido");out.println("Campo senha invalido");break;}
                                token = dados.get("token").toString();
                                nome = dados.get("nome").toString();
                                senha = Integer.parseInt(dados.get("senha").toString());
                                retorno = usuariosRepository.update(token,nome,senha,atual);
                                out.println(retorno);
                                break;
                            case "deletarUsuario":
                                if(dados.get("token") == null)
                                    { System.out.println("Campo token invalido");out.println("Campo token invalido");break;}
                                token = dados.get("token").toString();
                                retorno = usuariosRepository.deleta(token,atual);
                                out.println(retorno);
                                break;
                            case "login":
                                if(dados.get("usuario") == null)
                                    { System.out.println("Campo usuario invalido");out.println("Campo usuario invalido");break;}
                                if(dados.get("senha") == null)
                                    { System.out.println("Campo senha invalido");out.println("Campo senha invalido");break;}
                                user = dados.get("usuario").toString();
                                senha = Integer.parseInt(dados.get("senha").toString());
                                retorno = usuariosRepository.login(user,senha);
                                out.println(retorno);
                                atual = user;
                                break;
                            case "logout":
                                if(dados.get("token") == null)
                                    { System.out.println("Campo token invalido");out.println("Campo token invalido");break;}
                                token = dados.get("token").toString();
                                retorno = usuariosRepository.logout(token);
                                out.println(retorno);
                                break;
                            default:
                                System.out.println("Operação invalida");
                                out.println("Operação invalida");
                        }



                    }
                }
            }
        } catch (IOException e) {
            System.out.println("\nCliente desconectou");
        }
    }
}