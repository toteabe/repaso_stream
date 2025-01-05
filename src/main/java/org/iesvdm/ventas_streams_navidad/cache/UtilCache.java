package org.iesvdm.ventas_streams_navidad.cache;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Component;

@Component
public class UtilCache {

    public static final String CLIENTES_CACHE = "clientes";
    public static final String CLIENTE_CACHE = "cliente";

    @CacheEvict(cacheNames = {CLIENTE_CACHE, CLIENTES_CACHE}, allEntries = true)
    public void evictCache() {
        System.out.println("Se vacían todas las cachés...");
    }

    @CacheEvict(value = CLIENTE_CACHE, key= "#id")
    public void evictFromClienteCache(Integer id) {
        System.out.println("Se elimina entrada " + id + " de caché de cliente.");
    }
}
