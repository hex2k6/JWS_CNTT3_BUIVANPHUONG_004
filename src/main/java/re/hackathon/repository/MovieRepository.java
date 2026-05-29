package re.hackathon.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import re.hackathon.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Page<Movie> findByTitleContainingIgnoreCaseOrDirectorContainingIgnoreCaseirectorContainingIgnoreCase(
            String title, String director, Pageable pageable);
}
