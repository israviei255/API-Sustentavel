package API_Sustentavel.API_Sustentavel.entities;

import API_Sustentavel.API_Sustentavel.enums.CategoriaAcao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "acoes_sustentaveis")
public class AcaoSustentavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoriaAcao categoria;

    @Column(nullable = false)
    private LocalDate dataRealizacao;

    @Column(nullable = false)
    private String responsavel;

}
