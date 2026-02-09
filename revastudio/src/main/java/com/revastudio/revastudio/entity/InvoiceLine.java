package com.revastudio.revastudio.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "InvoiceLine")
public class InvoiceLine {
    @Id
    @Column(name = "InvoiceLineId", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer invoiceLineId;

    @Column(name = "UnitPrice", nullable = false)
    private Integer unitPrice;

    @Column(name = "Quantity", nullable = false)
    private Integer quantity;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(optional = false)
    @JoinColumn(name = "InvoiceId", nullable = false)
    private Invoice invoice;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(optional = false)
    @JoinColumn(name = "TrackId", nullable = false)
    private Track track;
}
