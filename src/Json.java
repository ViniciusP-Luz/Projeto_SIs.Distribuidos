public class Json {

    private StringBuilder json = new StringBuilder("{");

    public Json addchave(String chave, String valor){
        if(json.length()>1)
            json.append(",");
        json.append("\"").append(chave).append("\"");
        json.append(":");
        json.append("\"").append(valor).append("\"");
        return this;
        }
    public String build(){
        json.append("}");
        System.out.println("Enviado: " + json.toString());
        return json.toString();
    }
}

