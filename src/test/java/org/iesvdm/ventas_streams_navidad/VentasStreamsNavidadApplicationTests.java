package org.iesvdm.ventas_streams_navidad;

import org.iesvdm.ventas_streams_navidad.model.Cliente;
import org.iesvdm.ventas_streams_navidad.model.Comercial;
import org.iesvdm.ventas_streams_navidad.model.Pedido;
import org.iesvdm.ventas_streams_navidad.repository.ClienteRepository;
import org.iesvdm.ventas_streams_navidad.repository.ComercialRepository;
import org.iesvdm.ventas_streams_navidad.repository.PedidoRepository;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class VentasStreamsNavidadApplicationTests {

    @Autowired
    ClienteRepository cliRepo;

    @Autowired
    ComercialRepository comRepo;

    @Autowired
    PedidoRepository pedRepo;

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

        pedRepo.findAll().forEach(System.out::println);

        comRepo.findAll().forEach(System.out::println);

        cliRepo.findAll().forEach(System.out::println);

        Optional<Pedido> optPed = pedRepo.findById(17);

        if (optPed.isPresent()) {

            Pedido ped = optPed.get();

            Cliente cliAux = cliRepo.findById(ped.cliente().getId()).orElseThrow();
            System.out.println(cliAux);

            Comercial comAux = comRepo.findById(ped.comercial().getId()).orElseThrow();
            System.out.println(comAux);
        }

    }

    /**
     * 1. Devuelve un listado de todos los pedidos que se realizaron durante el año 2017,
     * cuya cantidad total sea superior a 500€.
     */
    @Test
    void test1() throws ParseException {

        //PISTA: Generación por sdf de fechas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date ultimoDia2016 = sdf.parse("2016-12-31");

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 2. Devuelve un listado con los identificadores de los clientes que NO han realizado algún pedido.
     */
    @Test
    void test2() {

        List<Cliente> list = cliRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 3. Devuelve el valor de la comisión de mayor valor que existe en la tabla comercial
     */
    @Test
    void test3() {

        List<Comercial> list = comRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 4. Devuelve el identificador, nombre y primer apellido de aquellos clientes cuyo segundo apellido no es NULL.
     * El listado deberá estar ordenado alfabéticamente por apellidos y nombre.
     */
    @Test
    void test4() {

        List<Cliente> list = cliRepo.findAll();

        //TODO STREAMS

    }

    /**
     * 5. Devuelve un listado con los nombres de los comerciales que terminan por "el" o "o".
     * Tenga en cuenta que se deberán eliminar los nombres repetidos.
     */
    @Test
    void test5() {

        List<Comercial> list = comRepo.findAll();

        //TODO STREAMS

    }


    /**
     * 6. Devuelve un listado de todos los clientes que realizaron un pedido durante el año 2017, cuya cantidad esté entre 300 € y 1000 €.
     */
    @Test
    void test6() {

        List<Pedido> list = pedRepo.findAll();

        //TODO STREAMS

    }


    /**
     * 7. Calcula la media del campo total de todos los pedidos realizados por el comercial Daniel Sáez
     */
    @Test
    void test7() {

        List<Comercial> list = comRepo.findAll();

        //TODO STREAMS


    }


    /**
     * 8. Devuelve un listado con todos los pedidos que se han realizado.
     * Los pedidos deben estar ordenados por la fecha de realización
     * , mostrando en primer lugar los pedidos más recientes
     */
    @Test
    void test8() {


        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS


    }

    /**
     * 9. Devuelve todos los datos de los dos pedidos de mayor valor.
     */
    @Test
    void test9() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 10. Devuelve un listado con los identificadores de los clientes que han realizado algún pedido.
     * Tenga en cuenta que no debe mostrar identificadores que estén repetidos.
     */
    @Test
    void test10() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 11. Devuelve un listado con el nombre y los apellidos de los comerciales que tienen una comisión entre 0.05 y 0.11.
     */
    @Test
    void test11() {

        List<Comercial> list = comRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 12. Devuelve el valor de la comisión de menor valor que existe para los comerciales.
     */
    @Test
    void test12() {

        List<Comercial> list = comRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 13. Devuelve un listado de los nombres de los clientes que
     * empiezan por A y terminan por n y también los nombres que empiezan por P.
     * El listado deberá estar ordenado alfabéticamente.
     */
    @Test
    void test13() {

        List<Comercial> list = comRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 14. Devuelve un listado de los nombres de los clientes
     * que empiezan por A y terminan por n y también los nombres que empiezan por P.
     * El listado deberá estar ordenado alfabéticamente.
     */
    @Test
    void test14() {

        List<Cliente> list = cliRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 15. Devuelve un listado de los clientes cuyo nombre no empieza por A.
     * El listado deberá estar ordenado alfabéticamente por nombre y apellidos.
     */
    @Test
    void test15() {

        List<Cliente> list = cliRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 16. Devuelve un listado con el identificador, nombre y los apellidos de todos
     * los clientes que han realizado algún pedido.
     * El listado debe estar ordenado alfabéticamente por apellidos y nombre y se deben eliminar los elementos repetidos.
     */
    @Test
    void test16() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 17. Devuelve un listado que muestre todos los pedidos que ha realizado cada cliente.
     * El resultado debe mostrar todos los datos del cliente primero junto con un sublistado de sus pedidos.
     * El listado debe mostrar los datos de los clientes ordenados alfabéticamente por nombre y apellidos.
     * <p>
     * Cliente [id=1, nombre=Aar�n, apellido1=Rivero, apellido2=G�mez, ciudad=Almer�a, categor�a=100]
     * Pedido [id=2, cliente=Cliente [id=1, nombre=Aar�n, apellido1=Rivero, apellido2=G�mez, ciudad=Almer�a, categor�a=100], comercial=Comercial [id=5, nombre=Antonio, apellido1=Carretero, apellido2=Ortega, comisi�n=0.12], total=270.65, fecha=2016-09-10]
     * Pedido [id=16, cliente=Cliente [id=1, nombre=Aar�n, apellido1=Rivero, apellido2=G�mez, ciudad=Almer�a, categor�a=100], comercial=Comercial [id=5, nombre=Antonio, apellido1=Carretero, apellido2=Ortega, comisi�n=0.12], total=2389.23, fecha=2019-03-11]
     * Pedido [id=15, cliente=Cliente [id=1, nombre=Aar�n, apellido1=Rivero, apellido2=G�mez, ciudad=Almer�a, categor�a=100], comercial=Comercial [id=5, nombre=Antonio, apellido1=Carretero, apellido2=Ortega, comisi�n=0.12], total=370.85, fecha=2019-03-11]
     * Cliente [id=2, nombre=Adela, apellido1=Salas, apellido2=D�az, ciudad=Granada, categor�a=200]
     * Pedido [id=12, cliente=Cliente [id=2, nombre=Adela, apellido1=Salas, apellido2=D�az, ciudad=Granada, categor�a=200], comercial=Comercial [id=1, nombre=Daniel, apellido1=S�ez, apellido2=Vega, comisi�n=0.15], total=3045.6, fecha=2017-04-25]
     * Pedido [id=7, cliente=Cliente [id=2, nombre=Adela, apellido1=Salas, apellido2=D�az, ciudad=Granada, categor�a=200], comercial=Comercial [id=1, nombre=Daniel, apellido1=S�ez, apellido2=Vega, comisi�n=0.15], total=5760.0, fecha=2015-09-10]
     * Pedido [id=3, cliente=Cliente [id=2, nombre=Adela, apellido1=Salas, apellido2=D�az, ciudad=Granada, categor�a=200], comercial=Comercial [id=1, nombre=Daniel, apellido1=S�ez, apellido2=Vega, comisi�n=0.15], total=65.26, fecha=2017-10-05]
     * ...
     */
    @Test
    void test17() {

        List<Cliente> list = cliRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 18. Devuelve un listado que muestre todos los pedidos en los que ha participado un comercial.
     * El resultado debe mostrar todos los datos de los comerciales y el sublistado de pedidos.
     * El listado debe mostrar los datos de los comerciales ordenados alfabéticamente por apellidos.
     */
    @Test
    void test18() {

        List<Comercial> list = comRepo.findAll();

    }

    /**
     * 19. Devuelve el nombre y los apellidos de todos los comerciales que ha participado
     * en algún pedido realizado por María Santana Moreno.
     */
    @Test
    void test19() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 20. Devuelve un listado que solamente muestre los comerciales que no han realizado ningún pedido.
     */
    @Test
    void test20() {

        List<Comercial> list = comRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 21. Calcula el número total de comerciales distintos que aparecen en la tabla pedido
     */
    @Test
    void test21() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 22. Calcula el máximo y el mínimo de total de pedido en un solo stream, transforma el pedido a un array de 2 double total, utiliza reduce junto con el array de double para calcular ambos valores.
     */
    @Test
    void test22() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 23. Calcula cuál es el valor máximo de categoría para cada una de las ciudades que aparece en cliente
     */
    @Test
    void test23() {

        List<Cliente> list = cliRepo.findAll();
        //TODO STREAMS

    }


    /**
     * 24. Calcula cuál es el máximo valor de los pedidos realizados
     * durante el mismo día para cada uno de los clientes. Es decir, el mismo cliente puede haber
     * realizado varios pedidos de diferentes cantidades el mismo día. Se pide que se calcule cuál es
     * el pedido de máximo valor para cada uno de los días en los que un cliente ha realizado un pedido.
     * Muestra el identificador del cliente, nombre, apellidos, la fecha y el valor de la cantidad.
     * Pista: utiliza collect, groupingBy, maxBy y comparingDouble métodos estáticos de la clase Collectors
     */
    @Test
    void test24() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 25. Calcula cuál es el máximo valor de los pedidos realizados durante el mismo día para cada uno de los clientes,
     * teniendo en cuenta que sólo queremos mostrar aquellos pedidos que superen la cantidad de 2000 €.
     * Pista: utiliza collect, groupingBy, filtering, maxBy y comparingDouble métodos estáticos de la clase Collectors
     */
    @Test
    void test25() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 26. Devuelve un listado con el identificador de cliente, nombre y apellidos
     * y el número total de pedidos que ha realizado cada uno de clientes durante el año 2017.
     */
    @Test
    void test26() throws ParseException {

        List<Cliente> list = cliRepo.findAll();
        //PISTA: Generación por sdf de fechas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date ultimoDia2016 = sdf.parse("2016-12-31");
        Date primerDia2018 = sdf.parse("2018-01-01");

        //TODO STREAMS


    }


    /**
     * 27. Devuelve cuál ha sido el pedido de máximo valor que se ha realizado cada año. El listado debe mostrarse ordenado por año.
     */
    @Test
    void test27() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

    /**
     * 28. Devuelve el número total de pedidos que se han realizado cada año.
     */
    @Test
    void test28() {

        List<Pedido> list = pedRepo.findAll();

        //TODO STREAMS

    }

    /**
     * 29. Devuelve los datos del cliente que realizó el pedido
     * <p>
     * más caro en el año 2019.
     */
    @Test
    void test29() throws ParseException {

        List<Pedido> list = pedRepo.findAll();

        //PISTA: Generación por sdf de fechas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date ultimoDia2018 = sdf.parse("2018-12-31");
        Date primerDia2020 = sdf.parse("2020-01-01");

        //TODO STREAMS

    }

    /**
     * 30. Calcula la estadísticas de total de todos los pedidos.
     * Pista: utiliza collect con summarizingDouble
     */
    @Test
    void test30() {

        List<Pedido> list = pedRepo.findAll();
        //TODO STREAMS

    }

}

