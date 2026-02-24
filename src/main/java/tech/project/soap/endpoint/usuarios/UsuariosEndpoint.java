package tech.project.soap.endpoint.usuarios;

import com.biblioteca.usuarios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import tech.project.soap.service.UsuarioService;

@Endpoint
@RequiredArgsConstructor
public class UsuariosEndpoint {

    private static final String NAMESPACE_URI = "http://biblioteca.com/usuarios";
    private final UsuarioService service;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CadastrarUsuarioRequest")
    @ResponsePayload
    public CadastrarUsuarioResponse cadastrarUsuario(@RequestPayload CadastrarUsuarioRequest request) {
        Usuario usuario = service.cadastrarUsuario(request);

        CadastrarUsuarioResponse response = new CadastrarUsuarioResponse();
        response.setUsuario(usuario);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ConsultarUsuarioPorCpfRequest")
    @ResponsePayload
    public ConsultarUsuarioPorCpfResponse consultarUsuarioPorCpf(@RequestPayload ConsultarUsuarioPorCpfRequest request) {
        Usuario usuario = service.consultarUsuarioPorCpf(request);

        ConsultarUsuarioPorCpfResponse response = new ConsultarUsuarioPorCpfResponse();
        response.setUsuario(usuario);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AtualizarUsuarioRequest")
    @ResponsePayload
    public AtualizarUsuarioResponse atualizarUsuario(@RequestPayload AtualizarUsuarioRequest request) {
        Usuario usuario = service.atualizarUsuario(request);

        AtualizarUsuarioResponse response = new AtualizarUsuarioResponse();
        response.setUsuario(usuario);

        return response;
    }
}
