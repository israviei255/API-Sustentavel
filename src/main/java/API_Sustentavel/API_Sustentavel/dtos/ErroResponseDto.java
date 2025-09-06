package API_Sustentavel.API_Sustentavel.dtos;

public record ErroResponseDto (
    String codErro,
    String mensagem,
    String causa,
    String excessaoClasseNome
) {}
