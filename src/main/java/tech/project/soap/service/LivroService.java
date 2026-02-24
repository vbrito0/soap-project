package tech.project.soap.service;

import com.biblioteca.livros.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.project.soap.endpoint.livros.mapper.LivroMapper;
import tech.project.soap.entity.livros.Livros;
import tech.project.soap.exception.NotFoundIsbnException;
import tech.project.soap.exception.NotFoundTituloException;
import tech.project.soap.repository.LivroRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository repository;
    private final LivroMapper mapper;

    public Livro cadastrarLivro(CadastrarLivroRequest request){
        Livros livroEntity = mapper.toEntity(request);

        return mapper.toJaxb(repository.save(livroEntity));
    }

    public Livro consultarLivroPorIsbn(ConsultarLivroPorIsbnRequest request) {
        Livros livros = repository.findByIsbn(request.getIsbn())
                .orElseThrow(() -> new NotFoundIsbnException(request.getIsbn()));

        return mapper.toJaxb(livros);
    }

    public List<Livro> listarDisponiveis() {
        return repository.findByQuantidadeDisponivelGreaterThan(0)
                .stream()
                .map(mapper::toJaxb)
                .collect(Collectors.toList());
    }

    public Livro atualizarInfoLivro(AtualizarInfoLivroRequest request) {
        Livros livros = repository.findByTitulo(request.getTitulo())
                .orElseThrow(() -> new NotFoundTituloException(request.getTitulo()));

        Livros livroAtualizado = mapper.atualizarEntity(request, livros);

        return mapper.toJaxb(repository.save(livroAtualizado));
    }
}
