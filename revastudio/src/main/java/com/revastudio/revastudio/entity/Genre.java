package com.revastudio.revastudio.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "Genre")
public class Genre {
    @Id
    @Column(name = "GenreId", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer genreId;

    @Column(name = "Name")
    private String name;
}
