package com.escola.projeto.java.mapper;

import com.escola.projeto.java.dto.AlunoDTO;
import com.escola.projeto.java.entity.Aluno;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AlunoMapper {

    //criar metodo quer tranforma lista de Alunos em lista de AlunosDTO

    public AlunoDTO entityToDTO(Aluno aluno) {
        AlunoDTO dto = new AlunoDTO();

        dto.setId(aluno.getId());
        dto.setNome(aluno.getNome());
        dto.setEmail(aluno.getEmail());
        dto.setIdade(aluno.getIdade());

        return dto;
    }

    public Aluno dtoToEntity(AlunoDTO dto) {
        Aluno aluno = new Aluno();

        aluno.setId(dto.getId());
        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setIdade(dto.getIdade());

        return aluno;
    }

    public List<AlunoDTO> entityToDTO(List<Aluno> alunos) {
        return alunos.stream()
                .map(this::entityToDTO)
                .toList();
    }
}
