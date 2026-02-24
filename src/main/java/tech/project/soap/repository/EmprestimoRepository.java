package tech.project.soap.repository;

import org.springframework.data.repository.CrudRepository;
import tech.project.soap.entity.emprestimos.Emprestimos;
import tech.project.soap.entity.usuarios.Usuarios;

import java.util.List;

public interface EmprestimoRepository extends CrudRepository<Emprestimos, Long> {
    List<Emprestimos> findByUsuario(Usuarios usuario);

    List<Emprestimos> findByDataDevolucaoIsNull();
}
