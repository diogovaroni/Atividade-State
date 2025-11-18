package EXERCICIO_STATE;

// Pedido já despachado para o cliente
public class EnviadoState implements State {

    private Pedido contexto;

    public EnviadoState(Pedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void pagar() {
        System.out.println("Pedido já foi pago.");
    }

    @Override
    public void enviar() {
        System.out.println("Pedido já está enviado.");
    }

    @Override
    public void entregar() {
        System.out.println("Pedido entregue ao cliente.");
        contexto.setEstado(new EntregueState(contexto));
    }

    @Override
    public void cancelar() {
        System.out.println("Não é possível cancelar um pedido que já foi enviado.");
    }
}

