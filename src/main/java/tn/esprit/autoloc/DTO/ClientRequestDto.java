package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 20, message = "Le nom ne doit pas depasser 20 caracteres")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    @Size(max = 20, message = "Le prenom ne doit pas depasser 20 caracteres")
    private String prenom;

    // facultatif (mais s'il est fourni, il doit etre valide)
    @Email(message = "Format d'email invalide")
    @Size(max = 20, message = "L'email ne doit pas depasser 20 caracteres")
    private String email;

    // facultatif
    @Size(max = 20, message = "Le telephone ne doit pas depasser 20 caracteres")
    private String telephone;
}
