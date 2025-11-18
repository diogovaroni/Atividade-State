package EXERCICIO_STATE;

// Pedido pago, aguardando envio
public class PagoState implements State {

    private Pedido contexto;

    public PagoState(Pedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void pagar() {
        System.out.println("Pedido já está pago.");
    }

    @Override
    public void enviar() {
        System.out.println("Pedido enviado ao cliente.");
        contexto.setEstado(new EnviadoState(contexto));
    }

    @Override
    public void entregar() {
        System.out.println("Pedido só pode ser entregue após ser enviado.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido cancelado antes do envio.");
        contexto.setEstado(new CanceladoState(contexto));
    }
}

