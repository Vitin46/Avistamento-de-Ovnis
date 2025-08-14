package br.com.fiap.ovnis.Ovni;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ovni")
public class Ovni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    @Column(name = "dT")
    private LocalDateTime dT;

    private String color;

    @Enumerated(EnumType.STRING)
    @NotNull
    private OvniShape shape;

    private Integer quantity;
}
