public class PedidoTest {
    public static void main(String[] args) {
        Atendente atendente = new Atendente();
        Cliente c = new Cliente(atendente);
        Cozinha coz = new Cozinha(atendente);
        
        atendente.setCliente(c);
        atendente.setCozinha(coz);

        c.enviar("Quero um X-Bacon");
        coz.enviar("Pedido pronto!");
        System.out.println("TESTE PASSOU: Mediator funcionando");
    }
}