package model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosCadastroCategoria(

        @NotBlank
        @Size(max = 100)
        String nome,

        @Size(max = 255)
        String descricao,

        @NotBlank
        @Pattern(regexp = "RECEITA|DESPESA")
        String tipo

) {
}