package com.malek.mangas.dto;

import java.util.Date;
import com.malek.mangas.entities.Demographie;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MangaDTO {
    private Long idManga;
    @NotNull
    @Size(min = 4, max = 100)
    private String nomManga;
    @Min(value = 5)
    @Max(value = 10000)
    private Double prixManga;
    @NotNull
    @PastOrPresent
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateCreation;
    @NotNull
    private Demographie demographie;
    private String nomDem;
}