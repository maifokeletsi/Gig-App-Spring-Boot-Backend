package com.example.connectednodes.advertisedgig;

import com.example.connectednodes.gigimage.GigImage;
import com.example.connectednodes.gigimage.GigImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdvertisedGigService {

    private final AdvertisedGigRepository gigRepository;
    private final GigImageRepository imageRepository;

    public List<AdvertisedGigResponseDTO> getGigsByUserId(Long userId) {
        return gigRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO) // convert each AdvertisedGig to AdvertisedGigResponseDTO
                .collect(Collectors.toList());
    }


    public AdvertisedGigResponseDTO createGig(AdvertisedGigRequestDTO dto, List<MultipartFile> files) throws IOException {
        AdvertisedGig gig = AdvertisedGig.builder()
                .payoutModel(dto.getPayoutModel())
                .fullPayout(dto.getFullPayout())
                .typeOfGig(dto.getTypeOfGig())
                .description(dto.getDescription())
                .isOpen(dto.getIsOpen())
                .block(dto.getBlock())
                .longitude(dto.getLongitude())
                .latitude(dto.getLatitude())
                .userId(dto.getUserId())
                .build();

        gig = gigRepository.save(gig);

        if (files != null) {
            for (MultipartFile file : files) {
                GigImage img = GigImage.builder()
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .data(file.getBytes())
                        .advertisedGig(gig)
                        .build();

                imageRepository.save(img);
                gig.getImages().add(img);
            }
        }

        return mapToDTO(gig);
    }

    public AdvertisedGigResponseDTO updateGig(Long gigId, AdvertisedGigRequestDTO dto, List<MultipartFile> files) throws IOException {
        AdvertisedGig gig = gigRepository.findById(gigId)
                .orElseThrow(() -> new RuntimeException("Gig not found with id: " + gigId));

        // Update fields
        gig.setPayoutModel(dto.getPayoutModel());
        gig.setFullPayout(dto.getFullPayout());
        gig.setTypeOfGig(dto.getTypeOfGig());
        gig.setDescription(dto.getDescription());
        gig.setIsOpen(dto.getIsOpen());
        gig.setBlock(dto.getBlock());
        gig.setLongitude(dto.getLongitude());
        gig.setLatitude(dto.getLatitude());
        // normally userId shouldn’t change, but if you want to allow it:
        // gig.setUserId(dto.getUserId());

        // Handle new files if provided
        if (files != null && !files.isEmpty()) {
            for (MultipartFile file : files) {
                GigImage img = GigImage.builder()
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .data(file.getBytes())
                        .advertisedGig(gig)
                        .build();

                imageRepository.save(img);
                gig.getImages().add(img);
            }
        }

        // Save updated gig
        gig = gigRepository.save(gig);

        return mapToDTO(gig);
    }


    public List<AdvertisedGigResponseDTO> getAllGigs() {
        return gigRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public AdvertisedGigResponseDTO getGig(Long id) {
        return gigRepository.findById(id).map(this::mapToDTO).orElseThrow();
    }

    public void deleteGig(Long id) {
        gigRepository.deleteById(id);
    }

    private AdvertisedGigResponseDTO mapToDTO(AdvertisedGig gig) {
        return AdvertisedGigResponseDTO.builder()
                .id(gig.getId())
                .payoutModel(gig.getPayoutModel())
                .fullPayout(gig.getFullPayout())
                .typeOfGig(gig.getTypeOfGig())
                .description(gig.getDescription())
                .isOpen(gig.getIsOpen())
                .block(gig.getBlock())
                .longitude(gig.getLongitude())
                .latitude(gig.getLatitude())
                .userId(gig.getUserId())
                .imagesIds(
                        gig.getImages().stream()
                                .map(GigImage::getId)
                                .collect(Collectors.toList())
                )
                .build();
    }
}
