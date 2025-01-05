package org.iesvdm.ventas_streams_navidad;

import org.iesvdm.ventas_streams_navidad.cache.UtilCache;
import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.iesvdm.ventas_streams_navidad.model.Comercial;
import org.iesvdm.ventas_streams_navidad.model.Pedido;
import org.iesvdm.ventas_streams_navidad.repository.ClienteRepository;
import org.iesvdm.ventas_streams_navidad.repository.ComercialRepository;
import org.iesvdm.ventas_streams_navidad.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Optional;

@SpringBootTest
public class VentasSpringDataJdbcTests {

    @Autowired
    ClienteRepository cliRepo;

    @Autowired
    ComercialRepository comRepo;

    @Autowired
    PedidoRepository pedRepo;

    @Autowired
    UtilCache utilCache;

    //    @Order(0)
    @Test
    void contextLoadsSaveByCliente() {

        var cliente = new Cliente(null,
                "Jose",
                "Martín",
                "Tejero",
                "Málaga",
                0,
                new HashSet<>());
        var comercial = new Comercial(null,
                "María",
                "Díaz",
                "Campos",
                1.5,
                null
        );
        comercial = comRepo.save(comercial);

        var pedido1 = new Pedido(null,
                100.5,
                LocalDate.now(),
                AggregateReference.to(comercial.id()),
                null
        );

        var pedido2 = new Pedido(null,
                200.5,
                LocalDate.now(),
                AggregateReference.to(comercial.id()),
                null
        );
        var pedido3 = new Pedido(null,
                300.5,
                LocalDate.now(),
                AggregateReference.to(comercial.id()),
                null
        );

        cliente.addPedido(pedido1);
        cliente.addPedido(pedido2);
        cliente.addPedido(pedido3);

        cliente = cliRepo.save(cliente);

        System.out.println(cliente);

    }

    //    @Order(1)
    @Test
    void contextLoadsSaveByComercial() {

        var cliente = new Cliente(null,
                "Jose",
                "Martín",
                "Tejero",
                "Málaga",
                0,
                null);
        cliente = cliRepo.save(cliente);

        var comercial = new Comercial(null,
                "María",
                "Díaz",
                "Campos",
                1.5,
                new HashSet<>()
        );

        var pedido1 = new Pedido(null,
                100.5,
                LocalDate.now(),
                null,
                AggregateReference.to(cliente.id())
        );
        var pedido2 = new Pedido(null,
                200.5,
                LocalDate.now(),
                null,
                AggregateReference.to(cliente.id())
        );
        var pedido3 = new Pedido(null,
                300.5,
                LocalDate.now(),
                null,
                AggregateReference.to(cliente.id())
        );

        comercial.addPedido(pedido1);
        comercial.addPedido(pedido2);
        comercial.addPedido(pedido3);

        comercial = comRepo.save(comercial);

        System.out.println(comercial);
    }

    @Test
    void contextLoadSaveByPedido() {

        var cliente = new Cliente(null,
                "Jose",
                "Martín",
                "Tejero",
                "Málaga",
                0,
                null);
        cliente = cliRepo.save(cliente);

        var comercial = new Comercial(null,
                "María",
                "Díaz",
                "Campos",
                1.5,
                null
        );
        comercial = comRepo.save(comercial);

        var pedido1 = new Pedido(null,
                100.5,
                LocalDate.now(),
                AggregateReference.to(comercial.id()),
                AggregateReference.to(cliente.id())
        );

        pedido1 = pedRepo.save(pedido1);
        utilCache.evictFromClienteCache(cliente.id());

        pedRepo.findAll().forEach(System.out::println);

        comRepo.findAll().forEach(System.out::println);

        cliRepo.findAll().forEach(System.out::println);

        Optional<Pedido> optPed = pedRepo.findById(17);

        if (optPed.isPresent()) {

            Pedido ped = optPed.get();

            System.out.println(ped);

            Cliente cliAux = cliRepo.findById(ped.cliente().getId()).orElseThrow();
            System.out.println(cliAux);

            Comercial comAux = comRepo.findById(ped.comercial().getId()).orElseThrow();
            System.out.println(comAux);
        }

    }

}