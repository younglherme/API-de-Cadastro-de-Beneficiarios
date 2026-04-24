package br.com.guisilva.beneficios.dtos;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BeneficiarioRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String telefone;

    @NotNull(message = "Data de nascimento é obrigatória")
    private LocalDate dataNascimento;

    @Valid
    private List<DocumentoDTO> documentos;
}