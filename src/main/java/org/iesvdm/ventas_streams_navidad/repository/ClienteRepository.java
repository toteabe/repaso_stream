package org.iesvdm.ventas_streams_navidad.repository;

import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;
import java.util.Optional;

import static org.iesvdm.ventas_streams_navidad.cache.UtilCache.*;

public interface ClienteRepository extends ListCrudRepository<Cliente, Integer> {

    @Cacheable(CLIENTES_BY_NOMBRE_CACHE)
    List<Cliente> findByNombre(String nombre);

    @Cacheable(CLIENTE_CACHE)
    @Override
    Optional<Cliente> findById(Integer id);

    @CachePut(value = CLIENTE_CACHE, key= "#result.id")
    @Override
    <S extends Cliente> S save(S entity);

    @CacheEvict(value = CLIENTE_CACHE, key= "#id")
    @Override
    void deleteById(Integer id);

}
