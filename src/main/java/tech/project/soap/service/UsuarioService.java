package tech.project.soap.service;

import com.biblioteca.usuarios.AtualizarUsuarioRequest;
import com.biblioteca.usuarios.CadastrarUsuarioRequest;
import com.biblioteca.usuarios.ConsultarUsuarioPorCpfRequest;
import com.biblioteca.usuarios.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.project.soap.endpoint.usuarios.mapper.UsuarioMapper;
import tech.project.soap.entity.usuarios.Usuarios;
import tech.project.soap.exception.NotFoundCpfException;
import tech.project.soap.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public Usuario cadastrarUsuario(CadastrarUsuarioRequest request) {
        Usuarios usuarios = mapper.toEntity(request);

        return mapper.toJaxb(repository.save(usuarios));
    }

    public Usuario consultarUsuarioPorCpf(ConsultarUsuarioPorCpfRequest request) {
        Usuarios usuarios = buscarUsuarioCPF(request.getCpf());

        return mapper.toJaxb(usuarios);
    }

    public Usuario atualizarUsuario(AtualizarUsuarioRequest request) {
        Usuarios usuarios = buscarUsuarioCPF(request.getUsuario().getCpf());
        Usuarios usuarioAtualizado = repository.save(mapper.atualizarEntity(request, usuarios));
        return mapper.toJaxb(usuarioAtualizado);
    }

    private Usuarios buscarUsuarioCPF(String cpf) {
        return repository.findByCpf(cpf)
                .orElseThrow(() -> new NotFoundCpfException(cpf));
    }
}
