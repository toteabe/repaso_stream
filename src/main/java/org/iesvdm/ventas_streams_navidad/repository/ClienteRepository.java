package org.iesvdm.ventas_streams_navidad.repository;

import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.springframework.data.repository.ListCrudRepository;

public interface ClienteRepository extends ListCrudRepository<Cliente, Integer> {
}
