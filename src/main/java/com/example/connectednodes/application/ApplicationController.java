package com.example.connectednodes.application;

import com.example.connectednodes.user.UserRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ApplicationRequestDTO dto) {
        try {
            String message = service.create(dto);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", message
            ));
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", ex.getMessage()
            ));
        }
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/advertisedGig/{advertisedGigId}")
    public List<ApplicationResponseDTO> getApplicationsByUserId(@PathVariable Long advertisedGigId) {
        return service.getApplicationsByGigId(advertisedGigId);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationResponseDTO> update(@PathVariable Integer id,
                                                         @RequestBody ApplicationRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/applications-grouped-gigs")
    public List<GigWithApplicationCount> getApplicationsGroupedByGig() {
        return service.getApplicationsGroupedByGig();
    }
}
