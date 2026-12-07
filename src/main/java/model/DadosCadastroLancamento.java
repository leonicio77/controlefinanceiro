package model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosCadastroLancamento(

    @NotBlank
    @Size(max = 255)
    String descricao,

    @NotNull
    @Positive
    BigDecimal valor,

    @NotNull
    LocalDate data,

    @NotBlank
    @Pattern(regexp = "RECEITA|DESPESA")
    String tipo

) {}