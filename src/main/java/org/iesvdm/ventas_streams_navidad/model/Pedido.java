package org.iesvdm.ventas_streams_navidad.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

import java.io.Serializable;
import java.time.LocalDate;

public record Pedido(@Id Integer id,
                     Double total,
                     LocalDate fecha,
                     AggregateReference<Comercial,Integer> comercial,
                     AggregateReference<Cliente, Integer> cliente) implements Serializable {
}
