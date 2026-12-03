package model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosCadastroCategoria(

        @NotBlank(message = "O nome deve ser informado.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
        String descricao,

        @NotBlank(message = "O tipo deve ser informado.")
        @Pattern(regexp = "RECEITA|DESPESA",
                 message = "O tipo deve ser RECEITA ou DESPESA.")
        String tipo

) {
}
