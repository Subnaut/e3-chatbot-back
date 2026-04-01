package com.loan.e3chatbotback.model;

import com.fasterxml.jackson.annotation.JsonView;
import com.loan.e3chatbotback.view.RecipeView;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView
    private Integer id;

    @Column
    @JsonView(RecipeView.class)
    private String name;
}
