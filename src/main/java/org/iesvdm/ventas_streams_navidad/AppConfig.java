package org.iesvdm.ventas_streams_navidad;

import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class AppConfig {

    @Bean
    ConcurrentMapCacheManager concurrentMapCacheManager() {
        var cache= new ConcurrentMapCacheManager();
        cache.setAllowNullValues(true);
        cache.setStoreByValue(true);
        //Necesita que los beans (records) que vayan a entrar en la
        //cache sean serializables
        return cache;
    }

}
