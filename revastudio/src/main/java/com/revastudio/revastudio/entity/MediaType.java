package com.revastudio.revastudio.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "MediaType")
public class MediaType {
    @Id
    @Column(name = "MediaTypeId", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mediaTypeId;

    @Column(name = "Name")
    private String name;
}
