package API_Sustentavel.API_Sustentavel.dtos;

import API_Sustentavel.API_Sustentavel.enums.CategoriaAcao;

import java.time.LocalDate;


public record AcaoSustentavelResponseDto(
   Long id,
   String titulo,
   String descricao,
   CategoriaAcao categoria,
   LocalDate dataRealizacao,
   String responsavel
) {}
