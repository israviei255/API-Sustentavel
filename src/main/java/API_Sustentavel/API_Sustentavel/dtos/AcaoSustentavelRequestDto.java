package API_Sustentavel.API_Sustentavel.dtos;

import API_Sustentavel.API_Sustentavel.enums.CategoriaAcao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;


public record AcaoSustentavelRequestDto(
   @NotBlank(message = "Título obrigatório")
   @Size(min = 6, max = 50, message = "O título deve ter entre 6 e 50 caracteres")
   String titulo,

   @NotBlank(message = "Descrição obrigatória")
   @Size(min = 10, max = 255, message = "A descrição deve ter entre 50 e 255 caracteres")
   String descricao,

   @NotBlank(message = "Categoria obrigatória")
   @Size(min = 6, max = 50, message = "A categoria deve ter entre 6 e 50 caracteres")
   CategoriaAcao categoria,

   @NotNull(message = "Data de realização obrigatória")
   @PastOrPresent(message = "A data do evento não pode ser futura")
   LocalDate dataRealizacao,

   @NotBlank(message = "Nome do responsável obrigatório")
   @Size(min = 6, max = 50, message = "O nome do responsável deve ter entre 6 e 50 caracteres")
   String responsavel
) {}
