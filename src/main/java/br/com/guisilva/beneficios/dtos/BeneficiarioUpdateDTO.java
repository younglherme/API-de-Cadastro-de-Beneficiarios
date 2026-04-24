package br.com.guisilva.beneficios.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BeneficiarioUpdateDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String telefone;

    @NotNull(message = "Data de nascimento é obrigatória")
    private LocalDate dataNascimento;
}