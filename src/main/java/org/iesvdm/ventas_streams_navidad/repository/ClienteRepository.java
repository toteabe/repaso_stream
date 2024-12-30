package org.iesvdm.ventas_streams_navidad.repository;

import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ClienteRepository extends ListCrudRepository<Cliente, Integer> {

    String CLIENTE_CACHE_KEY = "clientes";
    List<Cliente> findByNombre(String nombre);

    @CacheEvict(value = CLIENTE_CACHE_KEY, key= "#result.id")
    @Override
    <S extends Cliente> S save(S entity);

}
