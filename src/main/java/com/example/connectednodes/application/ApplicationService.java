package com.example.connectednodes.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository repository;

    public String create(ApplicationRequestDTO dto) {
        repository.findByUserIdAndAdvertisedGigId(dto.getUserId(), dto.getAdvertisedGigId())
                .ifPresent(existing -> {
                    throw new RuntimeException("You Have Already Applied For This Gig.");
                });
        Application application = Application.builder()
                .userId(dto.getUserId())
                .advertisedGigId(dto.getAdvertisedGigId())
                .status(dto.getStatus())
                .build();

        Application saved = repository.save(application);

        return "You Have Successfully Applied For The Gig, Your Gig Offerer Will Contact You For More Details.";
    }

    public List<ApplicationResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ApplicationResponseDTO getById(Integer id) {
        Application application = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application was not found"));
        return mapToResponse(application);
    }

    public ApplicationResponseDTO update(Integer id, ApplicationRequestDTO dto) {
        Application application = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setUserId(dto.getUserId());
        application.setAdvertisedGigId(dto.getAdvertisedGigId());
        application.setStatus(dto.getStatus());

        Application updated = repository.save(application);
        return mapToResponse(updated);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Application not found");
        }
        repository.deleteById(id);
    }

    public List<ApplicationResponseDTO> getApplicationsByGigId(Long gigId) {
        return repository.findByAdvertisedGigId(gigId)
                .stream()
                .map(this::mapToResponse) // ✅ reuse mapper instead of duplicating
                .toList();
    }

    private ApplicationResponseDTO mapToResponse(Application application) {
        return ApplicationResponseDTO.builder()
                .id(application.getId())
                .userId(application.getUserId())
                .advertisedGigId(application.getAdvertisedGigId())
                .status(application.getStatus())
                .build();
    }

    public List<GigWithApplicationCount> getApplicationsGroupedByGig() {
        List<Object[]> results = repository.findApplicationsGroupedByGig();
        List<GigWithApplicationCount> dtoList = new ArrayList<>();

        for (Object[] row : results) {
            GigWithApplicationCount dto = new GigWithApplicationCount(
                    ((Number) row[0]).longValue(),  // id
                    (String) row[1],               // block
                    (String) row[2],               // description
                    row[3] != null ? ((Number) row[3]).doubleValue() : null,  // full_payout
                    row[4] != null ? ((Boolean) row[4]) : null,               // is_open
                    row[5] != null ? ((Number) row[5]).doubleValue() : null,  // latitude
                    row[6] != null ? ((Number) row[6]).doubleValue() : null,  // longitude
                    (String) row[7],               // payout_model
                    (String) row[8],               // type_of_gig
                    row[9] != null ? ((Number) row[9]).longValue() : null,    // advertised_gig_id
                    ((Number) row[10]).longValue() // application_count
            );
            dtoList.add(dto);
        }

        return dtoList;
    }



    public List<Application> getApplicationsByGig(Long gigId) {
        return repository.findByAdvertisedGigId(gigId);
    }
}
