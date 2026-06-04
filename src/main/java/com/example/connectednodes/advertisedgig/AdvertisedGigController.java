package com.example.connectednodes.advertisedgig;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/advertised-gigs")
@RequiredArgsConstructor
public class AdvertisedGigController {

    private final AdvertisedGigService gigService;
    private final ObjectMapper objectMapper;

    @PostMapping
    public ResponseEntity<AdvertisedGigResponseDTO> createGig(
            @RequestPart("data") String data,
            @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) throws IOException {
        AdvertisedGigRequestDTO dto = objectMapper.readValue(data, AdvertisedGigRequestDTO.class);
        return ResponseEntity.ok(gigService.createGig(dto, files));
    }

    @GetMapping
    public ResponseEntity<List<AdvertisedGigResponseDTO>> getAllGigs() {
        return ResponseEntity.ok(gigService.getAllGigs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdvertisedGigResponseDTO> getGig(@PathVariable Long id) {
        return ResponseEntity.ok(gigService.getGig(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGig(@PathVariable Long id) {
        gigService.deleteGig(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AdvertisedGigResponseDTO>> getGigsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(gigService.getGigsByUserId(userId));
    }

    // --- UPDATE GIG ---
    @PutMapping("/{id}")
    public ResponseEntity<AdvertisedGigResponseDTO> updateGig(
            @PathVariable Long id,
            @RequestPart("gig") AdvertisedGigRequestDTO gigDto,
            @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) throws IOException {
        AdvertisedGigResponseDTO updatedGig = gigService.updateGig(id, gigDto, files);
        return ResponseEntity.ok(updatedGig);
    }
}
