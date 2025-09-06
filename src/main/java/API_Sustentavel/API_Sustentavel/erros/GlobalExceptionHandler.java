package API_Sustentavel.API_Sustentavel.erros;

import API_Sustentavel.API_Sustentavel.dtos.ErroResponseDto;
import API_Sustentavel.API_Sustentavel.erros.excessoes.recursonaoencontrado.RecursoNaoEncontradoException;
import API_Sustentavel.API_Sustentavel.erros.methodargumentnotvalid.AcaoSustentavelMethodArgumentNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponseDto> handle(Exception e) {
        return ResponseEntity.internalServerError().body(new ErroResponseDto(
                "500",
                e.getLocalizedMessage(),
                e.getCause() != null ? e.getCause().getLocalizedMessage(): null,
                e.getClass().getSimpleName()
        ));
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDto> handle(RecursoNaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroResponseDto(
                "404",
                e.getLocalizedMessage(),
                e.getCause() != null ? e.getCause().getLocalizedMessage(): null,
                e.getClass().getSimpleName()
        ));
    }

    @ExceptionHandler(AcaoSustentavelMethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDto> handle(AcaoSustentavelMethodArgumentNotValidException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponseDto(
                "400",
                e.getLocalizedMessage(),
                e.getCause() != null ? e.getCause().getLocalizedMessage(): null,
                e.getClass().getSimpleName()
        ));
    }
}
