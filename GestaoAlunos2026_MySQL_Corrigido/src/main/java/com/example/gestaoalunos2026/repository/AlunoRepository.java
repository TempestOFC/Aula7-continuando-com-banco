package com.example.gestaoalunos2026.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestaoalunos2026.model.Aluno;
public interface AlunoRepository extends JpaRepository<Aluno,Long>{}