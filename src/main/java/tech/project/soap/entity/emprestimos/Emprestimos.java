package tech.project.soap.entity.emprestimos;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.project.soap.entity.emprestimos.enums.StatusEmprestimo;
import tech.project.soap.entity.livros.Livros;
import tech.project.soap.entity.usuarios.Usuarios;
import tech.project.soap.utils.LocalDateTimeAdapter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "emprestimos")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Emprestimos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuarios usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livros livro;

    @Column(name = "data_emprestimo", nullable = false, updatable = false)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime dataEmprestimo;

    @Column(name = "data_prevista_devolucao")
    private LocalDateTime dataPrevistaDevolucao;

    @Column(name = "data_devolucao")
    private LocalDateTime dataDevolucao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEmprestimo status;

    @Column(name = "valor_multa", precision = 10, scale = 2)
    private BigDecimal valorMulta;

    @PrePersist
    protected void onCreate() {
        this.dataEmprestimo = LocalDateTime.now();
    }
}
