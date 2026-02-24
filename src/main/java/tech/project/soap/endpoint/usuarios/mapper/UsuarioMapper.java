package tech.project.soap.endpoint.usuarios.mapper;

import com.biblioteca.usuarios.AtualizarUsuarioRequest;
import com.biblioteca.usuarios.CadastrarUsuarioRequest;
import com.biblioteca.usuarios.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tech.project.soap.entity.usuarios.Usuarios;
import tech.project.soap.utils.ConverterDate;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import static java.util.Objects.nonNull;

@Component
@RequiredArgsConstructor
public class UsuarioMapper {

    private final ConverterDate converterDate;

    public Usuarios toEntity(CadastrarUsuarioRequest request) {
        if (request == null) { return null; }

        return Usuarios
                .builder()
                .nome(request.getUsuario().getNome())
                .cpf(request.getUsuario().getCpf())
                .email(request.getUsuario().getEmail())
                .telefone(request.getUsuario().getTelefone())
                .build();
    }

    public Usuario toJaxb(Usuarios entity) {
        if (entity == null) { return null; }

        Usuario usuario = new Usuario();
        usuario.setNome(entity.getNome());
        usuario.setCpf(entity.getCpf());
        usuario.setEmail(entity.getEmail());
        usuario.setTelefone(entity.getTelefone());
        usuario.setAtivo(entity.getAtivo());
        usuario.setDataCadastro(converterDate.converterToXmlCalendar(entity.getDataCadastro()));

        return usuario;
    }

    public Usuarios atualizarEntity(AtualizarUsuarioRequest request, Usuarios usuarios) {
        return Usuarios
                .builder()
                .id(usuarios.getId())
                .nome(nonNull(request.getUsuario().getNome()) ? request.getUsuario().getNome() : usuarios.getNome())
                .cpf(nonNull(request.getUsuario().getCpf()) ? request.getUsuario().getCpf() : usuarios.getCpf())
                .email(nonNull(request.getUsuario().getEmail()) ? request.getUsuario().getEmail() : usuarios.getEmail())
                .telefone(nonNull(request.getUsuario().getTelefone()) ? request.getUsuario().getTelefone() : usuarios.getTelefone())
                .dataCadastro(nonNull(request.getUsuario().getDataCadastro()) ? converterDate.convertToLocalDateTime(request.getUsuario().getDataCadastro()) : usuarios.getDataCadastro())
                .ativo(nonNull(request.getUsuario().isAtivo()) ? request.getUsuario().isAtivo() : usuarios.getAtivo())
                .build();
    }
}
