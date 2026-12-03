package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

  @Inject
  private EntityManager entityManager;// interfaz que permitrira interactuar desde la base

  @Override
  public void crear(Pedido pedido) {
    this.entityManager.persist(pedido);
  }

  @Override
  public Optional<Pedido> read(Integer id) {
    Pedido pedido = this.entityManager.find(Pedido.class, id);
    return Optional.ofNullable(pedido);
  }

  @Override
  public void update(Pedido pedido) {
    this.entityManager.merge(pedido);
  }

  @Override
  public void delete(Integer id) {
    Optional<Pedido> pedido = this.read(id);
    pedido.ifPresent(this.entityManager::remove);
    // this.entityManager.remove(pedido);
  }

  @Override
  public Optional<Pedido> readByNumber(String numero) {
    TypedQuery<Pedido> query = this.entityManager
        .createQuery("SELECT p FROM Pedido p WHERE p.numero = : numeroVariable", Pedido.class);
    query.setParameter("numeroVariable", numero);
    return Optional.ofNullable(query.getSingleResult());
  }

  @Override
  public List<Pedido> readAll() {
    TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);

    return query.getResultList();
  }

  // READ NATIVE QUERY
  @Override
  public Optional<Pedido> readByNumberNative(String numero) {
    Query myQuery = this.entityManager.createNativeQuery(
        "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", Pedido.class);

    myQuery.setParameter("numero", numero);
    Pedido pedido = (Pedido) myQuery.getSingleResultOrNull();
    return Optional.ofNullable(pedido);
  }

  @Override
  public List<Pedido> readAllNative() {
    Query myQuery = this.entityManager.createNativeQuery(
        "SELECT * FROM pedidos", Pedido.class);

    return (List<Pedido>) myQuery.getResultList();
  }

  // READ NAMED QUERY
  @Override
  public Optional<Pedido> readByNumberNamed(String numero) {
    TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
    miQuery.setParameter("numero", numero);
    Pedido pedido = null;
    if (!miQuery.getResultList().isEmpty()) {
      pedido = miQuery.getResultList().get(0);
    }
    return Optional.ofNullable(pedido);
  }

  @Override
  public Optional<Pedido> readByProductNamed(String producto) {
    TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
    miQuery.setParameter("producto", producto);
    Pedido pedido = null;
    if (!miQuery.getResultList().isEmpty()) {
      pedido = miQuery.getResultList().get(0);
    }
    return Optional.ofNullable(pedido);
  }

  // READ NAMED NATIVE QUERY
  @Override
  public Optional<Pedido> readByNumberNamedNative(String numero) {
    TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative", Pedido.class);
    miQuery.setParameter("numero", numero);
    Pedido pedido = null;
    if (!miQuery.getResultList().isEmpty()) {
      pedido = miQuery.getResultList().get(0);
    }
    return Optional.ofNullable(pedido);

  }

  @Override
  public Optional<Pedido> readByProductNamedNative(String producto) {
    TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",
        Pedido.class);
    miQuery.setParameter("producto", producto);
    Pedido pedido = null;
    if (!miQuery.getResultList().isEmpty()) {
      pedido = miQuery.getResultList().get(0);
    }
    return Optional.ofNullable(pedido);

  }

  //criteria api query -------------
  @Override
  public Optional<Pedido> readByNumberNamedCriteria(String numeroParametro) {
    //1. Creamos la clase que va ha construir la consulta
    CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();

    //2. Definimos que me va ha respoder la consulta
    CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);

    //3. Definimos la tabla a la que vamos a consultar
    Root<Pedido> entidad = miQuery.from(Pedido.class);

    //4. Definimos las condiciones de la consulta
    //Cada condicion es un predicado que puede ser and() u or()
    Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);

    //5. Definimos el SELECT de la consulta
    miQuery.select(entidad).where(condicion);

    TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
    Pedido pedido = null;
    if (!query.getResultList().isEmpty()) {
      pedido = query.getResultList().get(0);
    }
    return Optional.ofNullable(pedido);
    
  }

  @Override
  public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
    CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
    Root<Pedido> entidad = miQuery.from(Pedido.class);

    List<Predicate> condiciones = new ArrayList<>();

    //numero = numero todos nulos, una condicion, otro con tres condiciones
    if (numero != null) {
      Predicate condicionNumero = miBuilder.equal(entidad.get("numero"), numero);
    condiciones.add(condicionNumero);
    }
    
    if (producto != null) {
    Predicate condicionProducto = miBuilder.like(entidad.get("producto"), producto);
    condiciones.add(condicionProducto);
    }

    //Precio >= precio minimo
    if (precioMinimo != null) {
    Predicate condicionPrecio = miBuilder.greaterThanOrEqualTo(entidad.get("precioMinimo"), precioMinimo);
    condiciones.add(condicionPrecio);
    }
    
    //definimos la consulta
    miQuery.select(entidad).where(condiciones);


    TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
    return query.getResultList();
    
  }


}
