package ConsultasAPI;

public class FormatQuery {
    public String format(String cidade){
       String resposta = cidade.replace(' ','+');
        return resposta;
    }
}
