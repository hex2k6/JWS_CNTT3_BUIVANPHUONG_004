package re.hackathon.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import re.hackathon.dto.MovieRequest;
import re.hackathon.dto.MovieResponse;

public interface MovieService {
    MovieResponse create(MovieRequest request);
    Page<MovieResponse> getAll(String title, String director, Pageable pageable);
    MovieResponse update(Long id, MovieRequest request);
    MovieResponse partialUpdate(Long id, MovieRequest request);
    void delete(Long id);
}
