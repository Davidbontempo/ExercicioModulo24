public class Main {
    public static void main(String[] args) {
        // Testando com E-mail
        UsuarioService serviceEmail = new UsuarioService(new EmailNotificador());
        serviceEmail.registrar("João");

        System.out.println("--------------------------");

        // Testando com WhatsApp
        UsuarioService serviceWhatsapp = new UsuarioService(new WhatsappNotificador());
        serviceWhatsapp.registrar("Maria");

        System.out.println("--------------------------");

        // Testando com SMS
        UsuarioService serviceSms = new UsuarioService(new SmsNotificador());
        serviceSms.registrar("Carlos");
    }
}
