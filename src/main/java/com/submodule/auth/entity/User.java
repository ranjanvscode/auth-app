package com.submodule.auth.entity;

import com.submodule.auth.enums.Gender;
import com.submodule.auth.enums.Provider;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name = "";

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Gender gender = Gender.NOT_SPECIFIED;

    @Column(unique = true, nullable = false)
    private String email;

    @Builder.Default
    private boolean emailVerified = false;

    private String phoneNumber;

    @Builder.Default
    private boolean phoneVerified = false;

    @Column(nullable = false)
    private String password;

    @Builder.Default
    private String imageUrl = "https://res.cloudinary.com/dh2syh2li/image/upload/v1728264074/rmbfiihvtjpp7zjt6rpc.png";

    @Builder.Default
    private Instant createdDate = Instant.now();

    @Builder.Default
    private Instant updateDate = Instant.now();

    @Builder.Default
    private boolean accountNonExpired = true;

    @Builder.Default
    private boolean accountNonLocked = true;

    @Builder.Default
    private boolean credentialsNonExpired = true;

    @Builder.Default
    private boolean enabled = true;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Provider provider = Provider.LOCAL;

    private String providerId;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        createdDate = Instant.now();
        updateDate = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateDate = Instant.now();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getName().name()))
                .toList();
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
