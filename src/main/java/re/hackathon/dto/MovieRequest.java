package re.hackathon.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import re.hackathon.entity.Genre;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieRequest {

    @NotBlank(message = "Name cannot be empty")
    private String title;

    @NotBlank(message = "director cannot be empty")
    private String director;

    @Positive(message = "duration_minutes must be greater than 0")
    private Double duration_minutes;

    private Genre genre;
}
