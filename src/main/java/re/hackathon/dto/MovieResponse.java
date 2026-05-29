package re.hackathon.dto;

import lombok.*;
import re.hackathon.entity.Genre;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieResponse {
    private Long id;
    private String title;
    private String director;
    private Double duration_minutes;
    private Genre genre;
    private Boolean isDeleted;
}
