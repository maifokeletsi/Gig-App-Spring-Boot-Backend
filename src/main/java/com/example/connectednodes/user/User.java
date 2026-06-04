package com.example.connectednodes.user;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users") // avoid conflict with reserved word "user"
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String cellPhoneNum;
    private String socialMediaName;
    private String socialMediaUsername;

    // 🔗 Many-to-Many relationship with Role
    @ManyToMany(fetch = FetchType.EAGER)
    @JsonBackReference
    @JoinTable(
            name = "user_roles", // join table
            joinColumns = @JoinColumn(name = "user_id"), // foreign key to user
            inverseJoinColumns = @JoinColumn(name = "role_id") // foreign key to role
    )
    private Set<Role> roles = new HashSet<>();
}
