package model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosCadastroLancamento(

    @NotBlank(message = "A descrição deve ser informada.")
    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    String descricao,

    @NotNull(message = "O valor deve ser informado.")
    @Positive(message = "O valor deve ser maior que zero.")
    BigDecimal valor,

    @NotNull(message = "A data deve ser informada.")
    LocalDate data,

    @NotBlank(message = "O tipo deve ser informado.")
    @Pattern(regexp = "RECEITA|DESPESA",
             message = "O tipo deve ser RECEITA ou DESPESA.")
    String tipo

) {}
