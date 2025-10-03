package com.poll.pollapp.model;


import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "options")

public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String text;

    private int vote =0; //default

    @ManyToOne
    @JoinColumn(name = "poll_id")
    private Poll poll;
}
