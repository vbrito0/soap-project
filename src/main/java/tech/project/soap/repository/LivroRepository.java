package tech.project.soap.repository;

import org.springframework.data.repository.CrudRepository;
import tech.project.soap.entity.livros.Livros;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends CrudRepository<Livros, Long> {

    Optional<Livros> findByIsbn(String isbn);
    List<Livros> findByQuantidadeDisponivelGreaterThan(Integer quantidade);
    Optional<Livros> findByTitulo(String titulo);
}
