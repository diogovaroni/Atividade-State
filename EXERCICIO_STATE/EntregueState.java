package EXERCICIO_STATE;

// Pedido finalizado
public class EntregueState implements State {

    private Pedido contexto;

    public EntregueState(Pedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void pagar() {
        System.out.println("Pedido já foi entregue. Ação inválida.");
    }

    @Override
    public void enviar() {
        System.out.println("Pedido já foi entregue. Ação inválida.");
    }

    @Override
    public void entregar() {
        System.out.println("Pedido já está marcado como entregue.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido entregue não pode ser cancelado.");
    }
}

