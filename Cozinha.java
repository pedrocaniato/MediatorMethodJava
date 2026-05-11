public class Cozinha extends Componente {
    public Cozinha(Mediator m) { super(m); }
    public void enviar(String msg) { mediator.enviar(msg, this); }
    public void receberAviso(String msg) { System.out.println("Cozinha recebeu: " + msg); }
}