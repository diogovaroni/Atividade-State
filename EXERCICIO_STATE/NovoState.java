package EXERCICIO_STATE;

// Estado inicial do pedido
public class NovoState implements State {

    private Pedido contexto;

    public NovoState(Pedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void pagar() {
        System.out.println("Pagamento registrado. Pedido agora está PAGO.");
        contexto.setEstado(new PagoState(contexto));
    }

    @Override
    public void enviar() {
        System.out.println("Não é possível enviar um pedido que ainda não foi pago.");
    }

    @Override
    public void entregar() {
        System.out.println("Pedido não pode ser entregue antes de ser enviado.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido cancelado.");
        contexto.setEstado(new CanceladoState(contexto));
    }
}

