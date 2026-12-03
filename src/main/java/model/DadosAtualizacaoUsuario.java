package model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoUsuario(

		@NotBlank(message = "O nome deve ser informado.")
		@Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
		String nome,

        @NotBlank(message = "O email deve ser informado.")
        @Email(message = "Informe um email válido.")
        String email,

        @NotBlank(message = "A senha deve ser informada.")
        @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres.")
        String senha

) {
}
