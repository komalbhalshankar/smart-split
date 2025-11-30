package com.smartsplit.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    @Id @GeneratedValue
    private Long id;

    private String title;
    private double amount;
    private int people;

    @ManyToOne
    private User createdBy;
}
