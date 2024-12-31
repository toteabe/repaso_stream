package org.iesvdm.ventas_streams_navidad.config;


import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableCaching
@Configuration
public class AppConfig {

//    @Bean
//    public ConcurrentMapCacheManager concurrentMapCacheManager() {
//        var cache= new ConcurrentMapCacheManager();
//        cache.setAllowNullValues(true);
//        cache.setStoreByValue(true);
//        //Necesita que los beans (records) que vayan a entrar en la
//        //cache sean serializables
//        return cache;
//    }

}
