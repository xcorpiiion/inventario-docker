package br.com.docker.inventariodocker.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/itens") // O Player vai bater aqui
public class InventarioController {

    private static final Logger logger = LoggerFactory.getLogger(InventarioController.class);

    @GetMapping
    public String getItens() {
        logger.info(">>> PEDIDO RECEBIDO: O Player quer ver o inventário.");

        // Simulação de retorno do banco de dados
        return "[Espada Longa +5, Poção de Mana, 50 Moedas de Ouro]";
    }
}