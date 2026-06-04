package com.example.connectednodes.application;

public class GigWithApplicationCount {
    private Long id;
    private String block;
    private String description;
    private Double fullPayout;
    private Boolean isOpen;
    private Double latitude;
    private Double longitude;
    private String payoutModel;
    private String typeOfGig;
    private Long advertisedGigId;
    private Long applicationCount;

    public GigWithApplicationCount(Long id, String block, String description, Double fullPayout,
                                   Boolean isOpen, Double latitude, Double longitude,
                                   String payoutModel, String typeOfGig, Long advertisedGigId,
                                   Long applicationCount) {
        this.id = id;
        this.block = block;
        this.description = description;
        this.fullPayout = fullPayout;
        this.isOpen = isOpen;
        this.latitude = latitude;
        this.longitude = longitude;
        this.payoutModel = payoutModel;
        this.typeOfGig = typeOfGig;
        this.advertisedGigId = advertisedGigId;
        this.applicationCount = applicationCount;
    }

    // Getters
    public Long getId() { return id; }
    public String getBlock() { return block; }
    public String getDescription() { return description; }
    public Double getFullPayout() { return fullPayout; }
    public Boolean getIsOpen() { return isOpen; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }
    public String getPayoutModel() { return payoutModel; }
    public String getTypeOfGig() { return typeOfGig; }
    public Long getAdvertisedGigId() { return advertisedGigId; }
    public Long getApplicationCount() { return applicationCount; }
}
