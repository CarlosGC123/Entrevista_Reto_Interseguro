package soat.model;

import lombok.Getter;
import lombok.Setter;

//Generando metodos para cada atributo de la clase con Lombok
@Getter @Setter

public class Usuario {

    private String nro_placa;

    public Usuario(String nro_placa){
        this.nro_placa=nro_placa;
    }
}
