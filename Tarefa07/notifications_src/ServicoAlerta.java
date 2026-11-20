public class ServicoAlerta{
    Notificador notify;
    
    void alertaCritico(String mensagem){
        notify.enviar(" Alerta Crítico: "+ mensagem);
    }
}
