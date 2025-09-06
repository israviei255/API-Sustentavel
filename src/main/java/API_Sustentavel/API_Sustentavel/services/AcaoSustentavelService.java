package API_Sustentavel.API_Sustentavel.services;

import API_Sustentavel.API_Sustentavel.entities.AcaoSustentavel;
import API_Sustentavel.API_Sustentavel.enums.CategoriaAcao;
import API_Sustentavel.API_Sustentavel.erros.excessoes.recursonaoencontrado.AcaoSustentavelNaoEncontradoException;
import API_Sustentavel.API_Sustentavel.erros.methodargumentnotvalid.AcaoSustentavelMethodArgumentNotValidException;
import API_Sustentavel.API_Sustentavel.repositories.AcaoSustentavelRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import java.util.List;;

@Service
public class AcaoSustentavelService {

    private final AcaoSustentavelRepository acaoSustentavelRepository;
    public AcaoSustentavelService(AcaoSustentavelRepository acaoSustentavelRepository) {
        this.acaoSustentavelRepository = acaoSustentavelRepository;
    }

    public AcaoSustentavel saveAcao(AcaoSustentavel acaoSustentavel) {

        validate(acaoSustentavel);

        acaoSustentavelRepository.save(acaoSustentavel);
        return acaoSustentavel;
    }

    public List<AcaoSustentavel> findAllAcoes() {
        return acaoSustentavelRepository.findAll();
    }

    public AcaoSustentavel findByIdAcao(Long id) {
        AcaoSustentavel acaoSustentavel = acaoSustentavelRepository.findById(id).orElseThrow(() -> new AcaoSustentavelNaoEncontradoException(id));
        if (acaoSustentavel != null) {
            return acaoSustentavel;
        }
        return null;
    }

    public AcaoSustentavel updateAcao(AcaoSustentavel acaoSustentavel) {
        return acaoSustentavelRepository.save(acaoSustentavel);
    }

    public void deleteAcao(Long id) {
        AcaoSustentavel acaoSustentavel = findByIdAcao(id);
        if (acaoSustentavel != null) {
            acaoSustentavelRepository.deleteById(acaoSustentavel.getId());
        }
    }

    private void validate(AcaoSustentavel acaoSustentavel) {

        if (acaoSustentavel.getTitulo().length() < 6 || acaoSustentavel.getTitulo().length() > 50 || acaoSustentavel.getTitulo() == null) {
            throw new AcaoSustentavelMethodArgumentNotValidException("titulo");
        }
        if (acaoSustentavel.getDescricao().length() < 10 || acaoSustentavel.getDescricao().length() > 255 || acaoSustentavel.getDescricao() == null) {
            throw new AcaoSustentavelMethodArgumentNotValidException("descricao");
        }
        if (acaoSustentavel.getResponsavel().length() < 6 || acaoSustentavel.getResponsavel().length() > 50 || acaoSustentavel.getResponsavel() == null) {
            throw new AcaoSustentavelMethodArgumentNotValidException("responsavel");
        }

        LocalDate dataAtual = LocalDate.now();
        if (acaoSustentavel.getDataRealizacao().getYear() > dataAtual.getYear()) {
            throw new AcaoSustentavelMethodArgumentNotValidException("dataRealizacao");
        } else if (acaoSustentavel.getDataRealizacao().getMonthValue() > dataAtual.getMonthValue() && acaoSustentavel.getDataRealizacao().getYear() == dataAtual.getYear()) {
            throw new AcaoSustentavelMethodArgumentNotValidException("dataRealizacao");
        } else if (acaoSustentavel.getDataRealizacao().getDayOfMonth() > dataAtual.getDayOfMonth() && acaoSustentavel.getDataRealizacao().getMonthValue() == dataAtual.getMonthValue()) {
            throw new AcaoSustentavelMethodArgumentNotValidException("dataRealizacao");
        }

        if (acaoSustentavel.getCategoria() == null) {
            throw new AcaoSustentavelMethodArgumentNotValidException("categoria");
        }
    }
}
