package com.example.parcialdbp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Reference;
import com.example.parcialdbp.entity.user;
import com.example.parcialdbp.entity.Categoria;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor

public class club {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column
    private String descripcion; // maximo 300 char

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria categoria;

    @Column()
    @Reference()
    private Long presidentId;


}
