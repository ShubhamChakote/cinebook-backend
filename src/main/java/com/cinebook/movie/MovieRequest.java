package com.cinebook.movie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class MovieRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    @Positive
    private Integer durationMinutes;

    @NotNull
    private LocalDate releaseDate;

    @NotBlank
    private String language;

    @NotBlank
    private String genre;

    private String posterUrl;


}
