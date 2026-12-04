package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.aplication.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Hello Quarkus! ");
        
          Pedido p1 = new Pedido();
          p1.setFecha(LocalDateTime.now());
          p1.setNumero("PA4");
          p1.setPrecio(200.50);
          p1.setProducto("bus");
          
         this.pedidoService.guaradar(p1);
         /*
         * 
         * Optional<Pedido> pedido1 = this.pedidoService.buscarPorId(100);
         * 
         * if (pedido1.isPresent()) {
         * System.out.println("Pedido encontrado " + pedido1.getClass());
         * }else{
         * System.out.println("Pedido no encontrado");
         * }
         * 
         * //read by number
         * 
         * Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("10ab");
         * if (pedidoByNumber.isPresent()) {
         * System.out.println("Pedido encontrado por numero" + pedidoByNumber.get());
         * }else{
         * System.out.println("Pedido no encontrado");
         * }
         * 
         * // NATIVE QUERY
         * // Buscar por número
         * System.out.println("\nREAD - NATIVE QUERY\n");
         * Optional<Pedido> pedidoNat = this.pedidoService.buscarPorNumeroNative("PA2");
         * 
         * if (pedidoNat.isPresent()) {
         * System.out.println("Pedido encontrado: " + pedidoNat.get());
         * } else {
         * System.out.println("Pedido no encontrado");
         * }
         * 
         * // Listar todos
         * List<Pedido> listPedidoNat = this.pedidoService.listarTodoNative();
         * listPedidoNat.forEach(System.out::println);
         * 
         */




        

        // NAMED NATIVE QUERY
        Optional<Pedido> pedidoNamed = this.pedidoService.buscarPorNumeroNative("10ab");

        if (pedidoNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        
        Optional<Pedido> pedidoNamed2 = this.pedidoService.buscarPorNumeroNamed("10ab");

        if (pedidoNamed2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed2.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoNamed4 = this.pedidoService.buscarPorProductoNamed("10ab");

        if (pedidoNamed4.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed4.get());
        } else {
            System.out.println("Pedido no encontrado");
        }




        /*
        Optional<Pedido> pedidoNamed1 = this.pedidoService.buscarPorProductoNamedNative("Compu");

        if (pedidoNamed1.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoNamed1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // criteria api query

        Optional<Pedido> pedidoCriteria = this.pedidoService.buscarPorNumeroNamedCriteria("10");

        if (pedidoCriteria.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoCriteria.get());
        } else {
            System.out.println("Producto no encontrado");
        }
            */

        /*
        // 1
        List<Pedido> pedidos = this.pedidoService.buscarTodoFiltros(
                "FG",
                "%Laptop%",
                100.0);

        if (!pedidos.isEmpty()) {
            for (Pedido p : pedidos) {
                System.out.println("Pedido encontrado: " + p);
            }
        } else {
            System.out.println("No se encontraron pedidos");
        }
        // 2
        List<Pedido> pedidos2 = this.pedidoService.buscarTodoFiltros(
                "FG",
                null,
                null);

        if (!pedidos2.isEmpty()) {
            pedidos2.forEach(System.out::println);
        } else {
            System.out.println("No se encontraron pedidos");
        }

        // 3
        List<Pedido> pedidos3 = this.pedidoService.buscarTodoFiltros(
                null,
                "%Laptop%",
                null);

        pedidos3.forEach(System.out::println);

        // 4.
        List<Pedido> pedidos4 = this.pedidoService.buscarTodoFiltros(
                null,
                null,
                null);

        pedidos4.forEach(System.out::println);
    */
        return 0;
    }

}
