package co.com.apirest.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;

@Setter
@Getter
@Entity
@Table(name = "personas")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @Column(length = 30, nullable = false)
    private String name;

    @Column(length = 50, nullable = false)
    private String codigo;

    @Column(name = "precio_unitario", precision = 9, scale = 2)
    private BigDecimal precioUnitario;
}
