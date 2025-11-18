package EXERCICIO_STATE;

// Pedido cancelado, estado terminal
public class CanceladoState implements State {

    private Pedido contexto;

    public CanceladoState(Pedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void pagar() {
        System.out.println("Pedido cancelado. Não é possível pagar.");
    }

    @Override
    public void enviar() {
        System.out.println("Pedido cancelado. Não é possível enviar.");
    }

    @Override
    public void entregar() {
        System.out.println("Pedido cancelado. Não é possível entregar.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido já está cancelado.");
    }
}

