package API_Sustentavel.API_Sustentavel.erros.excessoes.recursonaoencontrado;

public class AcaoSustentavelNaoEncontradoException extends RecursoNaoEncontradoException {
    public AcaoSustentavelNaoEncontradoException(Long id) {

        super("Ação sustentável não encontrada com o id: " + id);
    }
}
