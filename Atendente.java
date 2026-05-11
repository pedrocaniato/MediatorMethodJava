public class Atendente implements Mediator {
    private Cozinha cozinha;
    private Cliente cliente;

    public void setCozinha(Cozinha c) { this.cozinha = c; }
    public void setCliente(Cliente cl) { this.cliente = cl; }

    @Override
    public void enviar(String mensagem, Componente componente) {
        if (componente == cliente) {
            cozinha.receberAviso(mensagem);
        } else {
            cliente.receberAviso(mensagem);
        }
    }
}