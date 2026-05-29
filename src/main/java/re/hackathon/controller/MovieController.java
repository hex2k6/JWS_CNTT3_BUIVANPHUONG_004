package re.hackathon.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.hackathon.dto.MovieRequest;
import re.hackathon.dto.MovieResponse;
import re.hackathon.service.MovieService;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    private final MovieService service;
    public MovieController(MovieService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<MovieResponse> create(@Valid  @RequestBody MovieRequest request) {
        return ResponseEntity.ok(service.create(request));
    }
    @GetMapping
    public ResponseEntity<Page<MovieResponse>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String manufacturer,
            Pageable pageable){
        return ResponseEntity.ok(service.getAll(name, manufacturer, pageable));
    }
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<MovieResponse> partialUpdate(
            @PathVariable Long id,
            @RequestBody MovieRequest request) {
        return ResponseEntity.ok(service.partialUpdate(id, request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
