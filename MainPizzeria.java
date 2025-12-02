//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;

public class MainPizzeria {
    public static void main(String[] args) {

        List<Pedido> pedidos = new ArrayList<>();

        pedidos.add(new PedidoPizza(
                "Ana Gomez",
                "Av. Principal 123",
                8.50,
                2,
                TipoComida.PIZZA,
                "Grande",
                "Queso extra"
        ));

        pedidos.add(new PedidoHamburguesa(
                "Carlos Ruiz",
                "Calle Secundaria 45",
                5.00,
                1,
                TipoComida.HAMBURGUESA,
                true,
                3
        ));

        pedidos.add(new PedidoPizza(
                "Lucía Mateos",
                "Jr. Las Flores 78",
                6.00,
                1,
                TipoComida.COMBO,
                "Mediana",
                "Bebida incluida"
        ));

        // DEMOSTRACIÓN POLIMÓRFICA: tratamos una lista de 'Pedido' y llamamos métodos
        System.out.println("EJECUCIÓN - DEMOSTRACIÓN POLIMÓRFICA");
        for (Pedido p : pedidos) {
            // cada objeto resuelve calcularTotal() y mostrarResumen() según su clase
            if (p instanceof OperacionesPedido) {
                OperacionesPedido op = (OperacionesPedido) p;
                op.mostrarResumen();
            }
        }

        System.out.println("\nPRACTICA COMPLETA - FIN.");
    }
}

