package com.junior.crud.Controller;


import com.junior.crud.entity.Pedido;
import com.junior.crud.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido    ")
public class PedidoController {

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    private final PedidoService service;

    @PostMapping
    public Pedido salvar(@RequestBody Pedido pedido){
            return service.salvar(pedido);
    }

    @GetMapping
    public List<Pedido> buscar(){
        return service.listartodos();
    }

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
}

