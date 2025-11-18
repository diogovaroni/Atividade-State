package EXERCICIO_STATE;

// Interface comum para todos os estados
// Define as ações que podem ocorrer em um pedido
public interface State {
    void pagar();
    void enviar();
    void entregar();
    void cancelar();
}
