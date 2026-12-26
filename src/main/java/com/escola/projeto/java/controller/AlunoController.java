package com.escola.projeto.java.controller;

import com.escola.projeto.java.dto.AlunoDTO;
import com.escola.projeto.java.entity.Aluno;
import com.escola.projeto.java.mapper.AlunoMapper;
import com.escola.projeto.java.service.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService service;

    private final AlunoMapper mapper;

    public AlunoController(AlunoService service, AlunoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    //@GetMapping
    public List<AlunoDTO> listar() {
        return mapper.entityToDTO(service.listar());
    }

    //CRIAR AQUI O METODO BUSCAR TODOS PAGINADO USAR @RequestParam
    //?size=10&page=0
    

    @GetMapping("/{id}")
    public AlunoDTO buscarPorId(@PathVariable Long id) {
       return mapper.entityToDTO(service.buscarPorId(id));
    }

    @PostMapping
    public AlunoDTO salvar(@RequestBody AlunoDTO dto) {
        return mapper.entityToDTO(service.salvar(mapper.dtoToEntity(dto)));
    }

    @PutMapping
    public AlunoDTO atualizar(@RequestBody AlunoDTO dto) {
        return mapper.entityToDTO(service.salvar(mapper.dtoToEntity(dto)));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @DeleteMapping
    public void deletar(@RequestBody Aluno aluno) {
        service.deletarTodos();
    }
}