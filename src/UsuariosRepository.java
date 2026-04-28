import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UsuariosRepository {
    private Map<String, Usuario> tabelausuarios = new ConcurrentHashMap<>();

    public String separatoken(String token){
        int posicao = token.indexOf("_");
        return token.substring(posicao+1);
    }

    public String cadastrar(String nome,String user, int senha){

        Json json = new Json();
        String resposta;
        String mensagem;
        if(this.getusuario(user) != null){
            resposta = "401";
            mensagem = "Usuario ja cadastrado";
        } else if ((nome.length()<5)||(nome.length()>20)) {
            resposta = "401";
            mensagem = "Nome invalido";
        } else if (senha>999999 || senha<100000) {
            resposta = "401";
            mensagem = "Senha invalida";
        }else {
            Usuario usuario = new Usuario(nome,user,senha);
            tabelausuarios.put(user,usuario);
            resposta = "200";
            mensagem = "Cadastrado com sucesso";
        }
        json.addchave("resposta",resposta);
        json.addchave("mensagem",mensagem);
        return json.build();
    }

    public String deleta(String user,String atual){
        user = separatoken(user);
        Usuario usuario  = this.getusuario(user);
        String resposta;
        String mensagem;
        Json json = new Json();
        if(!atual.equals(user)) {
            resposta = "401";
            mensagem = "Acesso negado";
        }else if(usuario != null){
            tabelausuarios.remove(user);
            resposta = "200";
            mensagem = "Deletado com sucesso";
        }else {
            resposta = "401";
            mensagem = "Token invalido";
        }
        json.addchave("resposta",resposta);
        json.addchave("mensagem", mensagem);
        return json.build();


    }

    public Usuario getusuario(String usuario){
        return tabelausuarios.get(usuario);
    }

    public String consultaUsuario(String user, String atual){
        String resposta;
        String mensagem;
        String nome;
        user = separatoken(user);
        Json json = new Json();
        Usuario usuario  = this.getusuario(user);
        if(usuario == null) {
            resposta = "401";
            mensagem = "Token invalido";
            json.addchave("resposta",resposta);
            json.addchave("mensagem",mensagem);
        } else if(!user.equals(atual)){
            resposta = "401";
            mensagem = "Acesso negado";
            json.addchave("resposta",resposta);
            json.addchave("mensagem",mensagem);
        } else{
            resposta = "200";
            nome = usuario.getNome();
            mensagem = usuario.getUsuario();
            json.addchave("resposta",resposta);
            json.addchave("nome",nome);
            json.addchave("usuario",mensagem);
        }
        return json.build();

    }

    public String update(String user, String nome, int senha, String atual) {
        String resposta;
        String mensagem;
        user = separatoken(user);
        Json json = new Json();
        if ((nome.length() < 5) || (nome.length() > 20)) {
            resposta = "401";
            mensagem = "Nome invalido";
        } else if (senha > 999999) {
            resposta = "401";
            mensagem = "Senha invalida";
        }else if(!atual.equals(user)){
            resposta = "401";
            mensagem = "Acesso negado";
        }else{
            resposta = "200";
            mensagem = "Atualizado com sucesso";
            Usuario usuario = getusuario(user);
            usuario.setNome(nome);
            usuario.setSenha(senha);
        }
        json.addchave("resposta",resposta);
        json.addchave("mensagem",mensagem);
        return json.build();

    }

    public String login(String user,int senha){
        String resposta;
        String mensagem;
        Usuario usuario = this.getusuario(user);
        Json json = new Json();
        if(usuario != null && senha == usuario.getSenha()) {
            resposta = "200";
            mensagem = String.format("usr_%s", user);
        }else {
            resposta = "401";
            mensagem = "Login ou senha invalidos";
        }
        json.addchave("resposta",resposta);
        json.addchave("token", mensagem);
        return json.build();
    }

    public String logout(String token){
        String resposta;
        String mensagem;
        String user = separatoken(token);
        Json json = new Json();
        if(getusuario(user) != null) {
            resposta = "200";
            mensagem = "Logout efetuado";
        }else {
            resposta = "401";
            mensagem = "Erro ao efeturar o login";
        }
        json.addchave("resposta",resposta);
        json.addchave("mensagem", mensagem);
        return json.build();
    }


}

