package API_Sustentavel.API_Sustentavel.erros.excessoes.recursonaoencontrado;

public abstract class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
