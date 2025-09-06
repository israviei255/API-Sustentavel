package API_Sustentavel.API_Sustentavel.controllers;

import API_Sustentavel.API_Sustentavel.dtos.AcaoSustentavelRequestDto;
import API_Sustentavel.API_Sustentavel.dtos.AcaoSustentavelResponseDto;
import API_Sustentavel.API_Sustentavel.entities.AcaoSustentavel;
import API_Sustentavel.API_Sustentavel.services.AcaoSustentavelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Valid
@RestController
@RequestMapping("acoes")
public class AcaoSustentavelController {

    private final AcaoSustentavelService acaoSustentavelService;

    public AcaoSustentavelController(AcaoSustentavelService acaoSustentavelService) {
        this.acaoSustentavelService = acaoSustentavelService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AcaoSustentavelResponseDto> getAllAcoesSustentaveis() {
        return acaoSustentavelService.findAllAcoes().stream().map( acaoSustentavel -> {
            AcaoSustentavelResponseDto dto = new AcaoSustentavelResponseDto(
                    acaoSustentavel.getId(),
                    acaoSustentavel.getTitulo(),
                    acaoSustentavel.getDescricao(),
                    acaoSustentavel.getCategoria(),
                    acaoSustentavel.getDataRealizacao(),
                    acaoSustentavel.getResponsavel()
            );
            return dto;
        }).toList();
    }

    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public AcaoSustentavelResponseDto getByIdAcaoSustentavel(@PathVariable Long id) {
        AcaoSustentavel acaoSustentavel = acaoSustentavelService.findByIdAcao(id);
        return new AcaoSustentavelResponseDto(
                acaoSustentavel.getId(),
                acaoSustentavel.getTitulo(),
                acaoSustentavel.getDescricao(),
                acaoSustentavel.getCategoria(),
                acaoSustentavel.getDataRealizacao(),
                acaoSustentavel.getResponsavel()
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AcaoSustentavelResponseDto postAcaoSustentavel(@RequestBody AcaoSustentavelRequestDto requestDto) {

        AcaoSustentavel acaoSustentavel = new AcaoSustentavel();
        acaoSustentavel.setTitulo(requestDto.titulo());
        acaoSustentavel.setDescricao(requestDto.descricao());
        acaoSustentavel.setCategoria(requestDto.categoria());
        acaoSustentavel.setDataRealizacao(requestDto.dataRealizacao());
        acaoSustentavel.setResponsavel(requestDto.responsavel());
        acaoSustentavelService.saveAcao(acaoSustentavel);

        AcaoSustentavelResponseDto responseDto = new AcaoSustentavelResponseDto(
                acaoSustentavel.getId(),
                acaoSustentavel.getTitulo(),
                acaoSustentavel.getDescricao(),
                acaoSustentavel.getCategoria(),
                acaoSustentavel.getDataRealizacao(),
                acaoSustentavel.getResponsavel()
        );

        return responseDto;
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public AcaoSustentavelResponseDto putAcaoSustentavel(@PathVariable Long id,
                                                         @RequestBody AcaoSustentavelRequestDto requestDto) {
        AcaoSustentavel acaoSustentavel = acaoSustentavelService.findByIdAcao(id);
        acaoSustentavel.setTitulo(requestDto.titulo());
        acaoSustentavel.setDescricao(requestDto.descricao());
        acaoSustentavel.setCategoria(requestDto.categoria());
        acaoSustentavel.setDataRealizacao(requestDto.dataRealizacao());
        acaoSustentavel.setResponsavel(requestDto.responsavel());
        acaoSustentavelService.updateAcao(acaoSustentavel);

        return new AcaoSustentavelResponseDto(
                acaoSustentavel.getId(),
                acaoSustentavel.getTitulo(),
                acaoSustentavel.getDescricao(),
                acaoSustentavel.getCategoria(),
                acaoSustentavel.getDataRealizacao(),
                acaoSustentavel.getResponsavel()
        );
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAcaoSustentavel(@PathVariable Long id) {
        acaoSustentavelService.deleteAcao(id);
    }
}
