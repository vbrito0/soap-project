package tech.project.soap.endpoint.livros.mapper;

import com.biblioteca.livros.AtualizarInfoLivroRequest;
import com.biblioteca.livros.CadastrarLivroRequest;
import com.biblioteca.livros.CategoriaLivro;
import com.biblioteca.livros.Livro;
import org.springframework.stereotype.Component;
import tech.project.soap.entity.livros.Livros;

import java.util.Objects;

@Component
public class LivroMapper {

    public Livros toEntity (CadastrarLivroRequest cadastrarLivroRequest) {
        if (cadastrarLivroRequest == null) {
            return null;
        }

        return Livros.
                builder().
                isbn(cadastrarLivroRequest.getLivro().getIsbn()).
                titulo(cadastrarLivroRequest.getLivro().getTitulo()).
                autor(cadastrarLivroRequest.getLivro().getAutor()).
                categoria(mapCategoria(cadastrarLivroRequest.getLivro().getCategoria())).
                anoPublicacao(cadastrarLivroRequest.getLivro().getAnoPublicacao()).
                quantidadeDisponivel(cadastrarLivroRequest.getLivro().getQuantidadeDisponivel()).
                quantidadeTotal(cadastrarLivroRequest.getLivro().getQuantidadeTotal()).
                build();
    }

    public Livro toJaxb (Livros livrosEntity) {
        if (livrosEntity == null) {
            return null;
        }

        Livro livro = new Livro();

        livro.setIsbn(livrosEntity.getIsbn());
        livro.setTitulo(livrosEntity.getTitulo());
        livro.setAutor(livrosEntity.getAutor());
        livro.setCategoria(mapCategoriaJaxb(livrosEntity.getCategoria()));
        livro.setAnoPublicacao(livrosEntity.getAnoPublicacao());
        livro.setQuantidadeDisponivel(livrosEntity.getQuantidadeDisponivel());
        livro.setQuantidadeTotal(livrosEntity.getQuantidadeTotal());

        return livro;
    }

    public Livros atualizarEntity(AtualizarInfoLivroRequest request, Livros livrosEntity) {
        return Livros.builder()
                .id(livrosEntity.getId())
                .isbn(livrosEntity.getIsbn())
                .titulo(Objects.nonNull(request.getLivro().getTitulo())
                        ? request.getLivro().getTitulo()
                        : livrosEntity.getTitulo())
                .autor(Objects.nonNull(request.getLivro().getAutor())
                        ? request.getLivro().getAutor()
                        : livrosEntity.getAutor())
                .categoria(Objects.nonNull(request.getLivro().getCategoria())
                        ? mapCategoria(request.getLivro().getCategoria())
                        : livrosEntity.getCategoria())
                .anoPublicacao(Objects.nonNull(request.getLivro().getAnoPublicacao())
                        ? request.getLivro().getAnoPublicacao()
                        : livrosEntity.getAnoPublicacao())
                .quantidadeDisponivel(Objects.nonNull(request.getLivro().getQuantidadeDisponivel())
                        ? request.getLivro().getQuantidadeDisponivel()
                        : livrosEntity.getQuantidadeDisponivel())
                .quantidadeTotal(Objects.nonNull(request.getLivro().getQuantidadeTotal())
                        ? request.getLivro().getQuantidadeTotal()
                        : livrosEntity.getQuantidadeTotal())
                .build();
    }

    private tech.project.soap.entity.livros.enums.CategoriaLivro mapCategoria(CategoriaLivro categoriaJaxb) {
        if (categoriaJaxb == null) {
            return null;
        }
        return tech.project.soap.entity.livros.enums.CategoriaLivro.valueOf(categoriaJaxb.value());
    }

    /**
     * Converte Enum Entity para CategoriaLivro JAXB
     */
    private CategoriaLivro mapCategoriaJaxb(tech.project.soap.entity.livros.enums.CategoriaLivro categoria) {
        if (categoria == null) {
            return null;
        }
        return CategoriaLivro.fromValue(categoria.name());
    }
}
