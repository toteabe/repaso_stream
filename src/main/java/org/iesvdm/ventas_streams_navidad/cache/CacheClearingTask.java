package org.iesvdm.ventas_streams_navidad.cache;

import org.springframework.cache.CacheManager;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import static org.iesvdm.ventas_streams_navidad.cache.UtilCache.CLIENTES_BY_NOMBRE_CACHE;
import static org.iesvdm.ventas_streams_navidad.cache.UtilCache.CLIENTE_CACHE;

//@Component
public class CacheClearingTask {

    private static final long ONE_HOUR_IN_MS = 3_600_000;

    private final CacheManager cacheManager;

    public CacheClearingTask(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    //@Scheduled(fixedRate = ONE_HOUR_IN_MS)
    public void clearStudentsCache() {
        var cache = cacheManager.getCache(CLIENTE_CACHE);
        if (cache != null) {
            cache.clear();
            System.out.println("Cache "+ CLIENTE_CACHE+" successfully cleared");
        }
        cache = cacheManager.getCache(CLIENTES_BY_NOMBRE_CACHE);
        if (cache != null) {
            cache.clear();
            System.out.println("Cache "+ CLIENTE_CACHE +" successfully cleared");
        }
    }

}
