package org.iesvdm.ventas_streams_navidad.cache;

import org.springframework.cache.annotation.CacheEvict;

public class UtilCache {

    public static final String CLIENTES_BY_NOMBRE_CACHE = "clientes";
    public static final String CLIENTE_CACHE = "cliente";

    @CacheEvict(cacheNames = {CLIENTE_CACHE, CLIENTES_BY_NOMBRE_CACHE}, allEntries = true)
    public void evictCache() {
        System.out.println("Se vacían todas las cachés...");
    }

}
