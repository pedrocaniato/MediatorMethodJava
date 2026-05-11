public class Cliente extends Componente {
    public Cliente(Mediator m) { super(m); }
    public void enviar(String msg) { mediator.enviar(msg, this); }
    public void receberAviso(String msg) { System.out.println("Cliente recebeu: " + msg); }
}