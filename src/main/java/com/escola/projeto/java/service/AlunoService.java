package com.escola.projeto.java.service;

import com.escola.projeto.java.entity.Aluno;
import com.escola.projeto.java.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    //DEVE SE RETORNAR UMA PAGINA DE ALUNOS E NÃO TODOS OS ALUNOS. EXEMPLO PAGINA 0 COM 10 ALUNOS
    public List<Aluno> listar() {
        return repository.findAll();
    }

    public Aluno buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Aluno salvar(Aluno aluno) {
        return repository.save(aluno);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public void deletarTodos() {
        repository.deleteAll();
    }
}