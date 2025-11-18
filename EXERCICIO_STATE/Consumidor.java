package EXERCICIO_STATE;

public class Consumidor {
    public static void main(String[] args) {

        /*
         * Justificativa do Design:
         * Neste exercício foi aplicado o padrão State, pois cada estado do pedido
         * possui comportamentos diferentes e regras específicas para as ações.
         * O uso desse padrão evita condicionais extensas dentro da classe Pedido,
         * promove baixo acoplamento (princípio SOLID: OCP) e permite que novos 
         * estados ou regras sejam adicionados sem modificar o código existente.
         */

        Pedido pedido = new Pedido();

        pedido.pagar();
        pedido.enviar();
        pedido.entregar();

        // Tentando ações inválidas
        pedido.cancelar();
        pedido.pagar();
    }
}
