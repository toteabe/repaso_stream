package org.iesvdm.ventas_streams_navidad.model;

import org.springframework.data.annotation.Id;

import java.io.Serializable;
import java.util.Set;

public record Comercial(@Id Integer id,
                        String nombre,
                        String apellido1,
                        String apellido2,
                        Double comision,
                        Set<Pedido> pedidos
                        ) implements Serializable {

    public void addPedido(Pedido pedido) {
        this.pedidos.add(pedido);
    }

    public boolean removePedido(Pedido pedido) {
        return this.pedidos.remove(pedido);
    }

}
