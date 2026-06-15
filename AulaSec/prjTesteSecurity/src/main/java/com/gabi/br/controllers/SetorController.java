package com.gabi.br.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gabi.br.entities.Setor;
import com.gabi.br.services.SetorService;

@RestController
@RequestMapping("/setores")
public class SetorController {

    private final SetorService setorService;

    @Autowired
    public SetorController(SetorService setorService) {
        this.setorService = setorService;
    }

    @PostMapping
    public Setor saveSetor(@RequestBody Setor setor) {
        return setorService.saveSetor(setor);
    }

    @GetMapping("/{id}")
    public Setor getSetorById(@PathVariable Long id) {
        return setorService.getSetorByid(id);
    }

    @GetMapping
    public List<Setor> getAllSetores() {
        return setorService.getAll();
    }

    @DeleteMapping("/{id}")
    public void deleteSetor(@PathVariable Long id) {
        setorService.deleteSetor(id);
    }
}