package com.example.connectednodes.gigimage;

import com.example.connectednodes.advertisedgig.AdvertisedGig;
import com.example.connectednodes.advertisedgig.AdvertisedGigRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class GigImageService {

    private final GigImageRepository gigImageRepository;
    private final AdvertisedGigRepository advertisedGigRepository;

    public GigImageService(GigImageRepository gigImageRepository,
                           AdvertisedGigRepository advertisedGigRepository) {
        this.gigImageRepository = gigImageRepository;
        this.advertisedGigRepository = advertisedGigRepository;
    }

    public GigImage uploadImage(Long gigId, MultipartFile file) throws IOException {
        AdvertisedGig gig = advertisedGigRepository.findById(gigId)
                .orElseThrow(() -> new RuntimeException("Gig not found"));

        GigImage gigImage = GigImage.builder()
                .fileName(file.getOriginalFilename())
                .fileType(file.getContentType())
                .data(file.getBytes())
                .advertisedGig(gig)
                .build();

        return gigImageRepository.save(gigImage);
    }

    public List<GigImage> getImagesByGig(Long gigId) {
        return gigImageRepository.findByAdvertisedGig_Id(gigId);
    }

    public Optional<GigImage> getImage(Long id) {
        return gigImageRepository.findById(id);
    }

    public GigImage updateImage(Long id, MultipartFile file) throws IOException {
        GigImage existing = gigImageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));

        existing.setFileName(file.getOriginalFilename());
        existing.setFileType(file.getContentType());
        existing.setData(file.getBytes());

        return gigImageRepository.save(existing);
    }

    public void deleteImage(Long id) {
        gigImageRepository.deleteById(id);
    }
}
