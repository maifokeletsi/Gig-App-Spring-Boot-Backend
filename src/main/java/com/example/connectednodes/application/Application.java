package com.example.connectednodes.application;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "application",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "advertised_gig_id"})
        }
)
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Long userId;
    private Long advertisedGigId;
    private String status;
}
