//Classe de Serviço

public class UsuarioService {
    private final Notificador notificador;

    // Injeção de dependência via construtor
    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrar(String nome) {
        System.out.println("Usuário " + nome + " registrado!");
        notificador.enviarMensagem("Bem vindo(a) " + nome + "!");
    }
}
