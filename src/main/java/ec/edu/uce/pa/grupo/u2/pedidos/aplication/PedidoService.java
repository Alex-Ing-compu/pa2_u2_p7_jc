package ec.edu.uce.pa.grupo.u2.pedidos.aplication;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pr;

    public void guaradar(Pedido pedido) {
        this.pr.crear(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id) {
        return this.pr.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pr.readByNumber(numero);
    }

    public void actualizar(Pedido pedido) {
        this.pr.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pr.delete(id);
    }

    public List<Pedido> buscarTodo() {
        return this.pr.readAll();
    }

    // NATIVE QUERY
    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pr.readByNumberNative(numero);
    }

    public List<Pedido> listarTodoNative() {
        return this.pr.readAllNative();
    }

    // NAMED QUERY
    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pr.readByNumberNamed(numero);
    }

    @MedirTiempo
    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pr.readByProductNamed(producto);
    }

    // NAMED NATIVE QUERY
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pr.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pr.readByProductNamedNative(producto);
    }

    //criteria api query
    public Optional<Pedido> buscarPorNumeroNamedCriteria(String numero) {
        return this.pr.readByNumberNamedCriteria(numero);
    }

    public List<Pedido> buscarTodoFiltros(String numero, String producto, Double precioMin) {
        return this.pr.readAllFiltros(numero, producto, precioMin);
    }
}
