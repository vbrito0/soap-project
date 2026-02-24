package tech.project.soap.repository;

import org.springframework.data.repository.CrudRepository;
import tech.project.soap.entity.usuarios.Usuarios;

import java.util.Optional;

public interface UsuarioRepository extends CrudRepository<Usuarios, Long> {

    Optional<Usuarios> findByCpf(String cpf);
}
