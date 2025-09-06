package API_Sustentavel.API_Sustentavel.erros.methodargumentnotvalid;

public abstract class MethodArgumentNotValidException extends RuntimeException {
    public MethodArgumentNotValidException(String attribute) {
        super("O atributo '" + attribute + "' é inválido");
    }
}
