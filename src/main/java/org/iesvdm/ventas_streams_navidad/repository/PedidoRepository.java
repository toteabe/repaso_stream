package org.iesvdm.ventas_streams_navidad.repository;

import org.iesvdm.ventas_streams_navidad.model.Pedido;
import org.springframework.data.repository.ListCrudRepository;

public interface PedidoRepository extends ListCrudRepository<Pedido, Integer> {
}
