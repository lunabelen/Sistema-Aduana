package cl.duocuc.tareaspendientes.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tarea {
    @NotNull(message = "el id no puede ser nulo")
    private int id;

    @NotBlank(message = " debe tener una descripcion")
    private String descripcion;

    @NotNull(message = "la tarea debe tener estado completado True o False")
    private Boolean completado;
}
