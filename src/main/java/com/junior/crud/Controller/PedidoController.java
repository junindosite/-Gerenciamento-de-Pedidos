package com.junior.crud.Controller;


import com.junior.crud.entity.Pedido;
import com.junior.crud.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PedidoController {

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    private final PedidoService service;

    @PostMapping
    public Pedido salvar(@RequestBody Pedido pedido){
            return service.salvar(pedido);
    }



}
