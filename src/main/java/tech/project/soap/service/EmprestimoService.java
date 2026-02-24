package tech.project.soap.service;

import com.biblioteca.emprestimos.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.project.soap.endpoint.emprestimos.mapper.EmprestimoMapper;
import tech.project.soap.entity.emprestimos.Emprestimos;
import tech.project.soap.entity.livros.Livros;
import tech.project.soap.entity.usuarios.Usuarios;
import tech.project.soap.exception.NotFoundCpfException;
import tech.project.soap.exception.NotFoundIdEmprestimoException;
import tech.project.soap.exception.NotFoundIsbnException;
import tech.project.soap.repository.EmprestimoRepository;
import tech.project.soap.repository.LivroRepository;
import tech.project.soap.repository.UsuarioRepository;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private static final int PRAZO_DIAS = 14;
    private static final BigDecimal VALOR_MULTA_DIA = BigDecimal.valueOf(3);

    private final EmprestimoRepository emprestimoRepository;
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final EmprestimoMapper emprestimoMapper;
    private final Clock clock;

    @Transactional(readOnly = true)
    public Emprestimo registrarEmprestimo(RegistrarEmprestimoRequest request) {

        Usuarios usuario = usuarioRepository.findByCpf(request.getCpfUsuario())
                .orElseThrow(() -> new NotFoundCpfException(request.getCpfUsuario()));

        Livros livro = livroRepository.findByIsbn(request.getIsbnLivro())
                .orElseThrow(() -> new NotFoundIsbnException(request.getIsbnLivro()));

        Emprestimos emprestimo = emprestimoMapper.toEntity(request, usuario, livro);
        Emprestimos salvo = emprestimoRepository.save(emprestimo);

        return emprestimoMapper.toJaxb(salvo);
    }

    @Transactional(readOnly = true)
    public RegistrarDevolucaoResponse registrarDevolucao(RegistrarDevolucaoRequest request) {

        Emprestimos emprestimo = emprestimoRepository.findById(request.getEmprestimoId())
                .orElseThrow(() -> new NotFoundIdEmprestimoException(request.getEmprestimoId()));

        int diasAtraso = verificarDiasEmAtraso(emprestimo);
        BigDecimal valorMulta = calcularValorMulta(diasAtraso);

        RegistrarDevolucaoResponse response = new RegistrarDevolucaoResponse();
        response.setEmprestimo(emprestimoMapper.toJaxb(emprestimo));
        response.setDiasAtraso(diasAtraso);
        response.setValorMulta(valorMulta);

        if (diasAtraso > 0) {
            response.setMensagem(
                    String.format("Empréstimo atrasado em %d dias. Multa: R$ %s", diasAtraso, valorMulta)
            );
        } else {
            response.setMensagem("Empréstimo devolvido dentro do prazo. Sem multa.");
        }

        return response;
    }

    @Transactional(readOnly = true)
    public ConsultarHistoricoResponse consultarHistorico(ConsultarHistoricoRequest request) {

        Usuarios usuario = usuarioRepository.findByCpf(request.getCpfUsuario())
                .orElseThrow(() -> new NotFoundCpfException(request.getCpfUsuario()));

        List<Emprestimos> emprestimos = emprestimoRepository.findByUsuario(usuario);

        ConsultarHistoricoResponse response = new ConsultarHistoricoResponse();

        emprestimos.stream()
                .map(emprestimoMapper::toJaxb)
                .forEach(response.getEmprestimos()::add);

        return response;
    }

    @Transactional(readOnly = true)
    public ListarEmprestimosAtivosResponse listarEmprestimosAtivos() {

        List<Emprestimos> ativos = emprestimoRepository.findByDataDevolucaoIsNull();

        ListarEmprestimosAtivosResponse response = new ListarEmprestimosAtivosResponse();

        ativos.stream()
                .map(emprestimoMapper::toJaxb)
                .forEach(response.getEmprestimos()::add);

        return response;
    }

    private int verificarDiasEmAtraso(Emprestimos emprestimo) {

        LocalDateTime agora = LocalDateTime.now(clock);
        LocalDateTime dataLimite = emprestimo.getDataEmprestimo().plusDays(PRAZO_DIAS);

        if (agora.isAfter(dataLimite)) {
            return (int) ChronoUnit.DAYS.between(dataLimite, agora);
        }

        return 0;
    }

    private BigDecimal calcularValorMulta(int diasAtraso) {

        if (diasAtraso <= 0) {
            return BigDecimal.ZERO;
        }

        return VALOR_MULTA_DIA.multiply(BigDecimal.valueOf(diasAtraso));
    }
}
