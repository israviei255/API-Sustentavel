package API_Sustentavel.API_Sustentavel.enums;

public enum CategoriaAcao {
    DOACAO,
    RECICLAGEM,
    PLANTIO,
    EDUCACAO_AMBIENTAL;

    public static CategoriaAcao fromStringOrNull(String valor) {
        if (valor == null) return null;
        try {
            return CategoriaAcao.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
