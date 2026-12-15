public class SmsNotificador implements Notificador {
    @Override
    public void enviarMensagem (String mensagem) {
        System.out.println("[SMS] Enviando mensagem: " + mensagem);
    }
}
