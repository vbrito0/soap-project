package tech.project.soap.endpoint.emprestimos.mapper;

import com.biblioteca.emprestimos.Emprestimo;
import com.biblioteca.emprestimos.RegistrarEmprestimoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tech.project.soap.entity.emprestimos.Emprestimos;
import tech.project.soap.entity.emprestimos.enums.StatusEmprestimo;
import tech.project.soap.entity.livros.Livros;
import tech.project.soap.entity.usuarios.Usuarios;
import tech.project.soap.utils.ConverterDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class EmprestimoMapper {

    private final ConverterDate converterDate;

    public Emprestimos toEntity (RegistrarEmprestimoRequest registrarEmprestimoRequest, Usuarios usuarios, Livros livros) {
        if (registrarEmprestimoRequest == null) {
            return null;
        }

        return Emprestimos.
                builder().
                usuario(usuarios).
                livro(livros).
                dataEmprestimo(LocalDateTime.now()).
                dataPrevistaDevolucao(LocalDateTime.now().plusDays(14)).
                status(StatusEmprestimo.ATIVO).
                valorMulta(BigDecimal.ZERO).
                build();
    }

    public Emprestimo toJaxb(Emprestimos emprestimoEntity) {
        if  (emprestimoEntity == null) {
            return null;
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(emprestimoEntity.getId());
        emprestimo.setCpfUsuario(emprestimoEntity.getUsuario().getCpf());
        emprestimo.setIsbnLivro(emprestimoEntity.getLivro().getIsbn());
        emprestimo.setDataEmprestimo(converterDate.converterToXmlCalendar(emprestimoEntity.getDataEmprestimo()));
        emprestimo.setDataPrevistaDevolucao(converterDate.converterToXmlCalendar(emprestimoEntity.getDataPrevistaDevolucao()));
        emprestimo.setDataDevolucao(converterDate.converterToXmlCalendar(emprestimoEntity.getDataDevolucao()));
        emprestimo.setStatus(mapStatusJaxb(emprestimoEntity.getStatus()));
        emprestimo.setValorMulta(emprestimoEntity.getValorMulta());

        return emprestimo;
    }

    private tech.project.soap.entity.emprestimos.enums.StatusEmprestimo mapStatus(com.biblioteca.emprestimos.StatusEmprestimo statusEmprestimoJaxb) {
        if (statusEmprestimoJaxb == null) {
            return null;
        }
        return tech.project.soap.entity.emprestimos.enums.StatusEmprestimo.valueOf(statusEmprestimoJaxb.value());
    }

    /**
     * Converte Enum Entity para CategoriaLivro JAXB
     */
    private com.biblioteca.emprestimos.StatusEmprestimo mapStatusJaxb(tech.project.soap.entity.emprestimos.enums.StatusEmprestimo statusEmprestimo) {
        if (statusEmprestimo == null) {
            return null;
        }
        return com.biblioteca.emprestimos.StatusEmprestimo.fromValue(statusEmprestimo.name());
    }
}
