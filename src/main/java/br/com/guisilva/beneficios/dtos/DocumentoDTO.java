package br.com.guisilva.beneficios.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class DocumentoDTO {

    private Long id;

    @NotBlank(message = "CPF é obrigatório")
    private String cpf;
}