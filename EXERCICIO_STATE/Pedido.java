package EXERCICIO_STATE;

// Classe contexto que mantém o estado atual do pedido
public class Pedido {

    private State estado;

    public Pedido() {
        // Estado inicial do pedido
        this.estado = new NovoState(this);
    }

    public void setEstado(State novoEstado) {
        this.estado = novoEstado;
    }

    // Métodos que delegam o comportamento ao estado atual
    public void pagar() {
        estado.pagar();
    }

    public void enviar() {
        estado.enviar();
    }

    public void entregar() {
        estado.entregar();
    }

    public void cancelar() {
        estado.cancelar();
    }
}

