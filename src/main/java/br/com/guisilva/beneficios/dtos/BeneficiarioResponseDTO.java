package br.com.guisilva.beneficios.dtos;


import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class BeneficiarioResponseDTO {

    private Long id;
    private String nome;
    private String telefone;
    private LocalDate dataNascimento;
    private List<DocumentoDTO> documentos;
}
