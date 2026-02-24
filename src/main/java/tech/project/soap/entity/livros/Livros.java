package tech.project.soap.entity.livros;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.project.soap.entity.emprestimos.Emprestimos;
import tech.project.soap.entity.livros.enums.CategoriaLivro;
import tech.project.soap.utils.LocalDateTimeAdapter;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "livros")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String isbn;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String autor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoriaLivro categoria;

    private Integer anoPublicacao;

    @Column(nullable = false)
    private Integer quantidadeDisponivel;

    @Column(nullable = false)
    private Integer quantidadeTotal;

    @Column(nullable = false, updatable = false)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime dataCadastro;

    @OneToMany(mappedBy = "livro")
    private List<Emprestimos> emprestimos;

    @PrePersist
    protected void onCreate() {
        dataCadastro = LocalDateTime.now();
    }
}
