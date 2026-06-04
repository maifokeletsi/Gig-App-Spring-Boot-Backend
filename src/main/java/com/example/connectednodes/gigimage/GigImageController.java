package com.example.connectednodes.gigimage;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/gig-images")
public class GigImageController {

    private final GigImageService gigImageService;

    public GigImageController(GigImageService gigImageService) {
        this.gigImageService = gigImageService;
    }

    @PostMapping("/upload/{gigId}")
    public ResponseEntity<GigImage> uploadImage(
            @PathVariable Long gigId,
            @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(gigImageService.uploadImage(gigId, file));
    }

    @GetMapping("/gig/{gigId}")
    public ResponseEntity<List<GigImage>> getImagesByGig(@PathVariable Long gigId) {
        return ResponseEntity.ok(gigImageService.getImagesByGig(gigId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        return gigImageService.getImage(id)
                .map(image -> ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + image.getFileName() + "\"")
                        .contentType(MediaType.parseMediaType(image.getFileType()))
                        .body(image.getData()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GigImage> updateImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(gigImageService.updateImage(id, file));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        gigImageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }
}
