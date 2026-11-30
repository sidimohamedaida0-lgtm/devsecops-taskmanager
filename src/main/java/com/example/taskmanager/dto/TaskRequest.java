package com.example.taskmanager.dto;

import com.example.taskmanager.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Données acceptées par l'API : seuls ces champs peuvent être fournis par le client
 * (protection contre l'affectation de masse / mass assignment).
 */
public record TaskRequest(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100, message = "Le titre ne doit pas dépasser 100 caractères")
        String title,

        @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
        String description,

        TaskStatus status) {

    public TaskStatus statusOrDefault() {
        return status == null ? TaskStatus.TODO : status;
    }
}
