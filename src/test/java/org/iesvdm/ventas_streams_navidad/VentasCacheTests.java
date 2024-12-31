package org.iesvdm.ventas_streams_navidad;

import static org.assertj.core.api.Assertions.*;
import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.iesvdm.ventas_streams_navidad.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
public class VentasCacheTests {

    @Autowired
    ClienteRepository cliRepo;

    @Test
    void cacheTest() {
        Optional<Cliente> optCli = cliRepo.findById(1);
        assertThat(optCli).isPresent();

        System.out.println(optCli.get());

        //Buscamos de nuevo y en esta el objeto se recupera de
        //cache sin lanzar query a bbdd
        optCli = cliRepo.findById(1);
        assertThat(optCli).isPresent();

        System.out.println(optCli.get());
    }

}
