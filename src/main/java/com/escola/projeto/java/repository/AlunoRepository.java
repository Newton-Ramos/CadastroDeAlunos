package com.escola.projeto.java.repository;

import com.escola.projeto.java.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    //Page<Aluno>
    //Page<Aluno> findAll(Pageable pageable);
}