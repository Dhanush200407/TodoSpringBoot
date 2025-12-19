package com.example.jwt.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data // give getter and setter for th below variables
public class Todos {
    @Id
    @GeneratedValue
    Long id;
    @NotBlank
    @NotNull
    @Schema(name="title",example = "Complete Spring Boot")
    String title;
    Boolean isCompleted;

}