package com.fluxgate.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Tenant entity represents a customer/organization using the API gateway
 * Each tenant has their own API key and subscription plan
 */
@Entity
@Table(name = "tenants", indexes = {
        @Index(name = "ïdx_api_key", columnList = "apiKey"),
        @Index(name = "idx_email", columnList = "email"),
        @Index(name = "idx_stripe_customer", columnList = "stripeCustomerId")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 64)
    private String apiKey;

    @NotBlank(message = "Name is required")
    @Column(nullable = false, length = 100)
    private String name;

    @Email(message = "Valid email is requred")
    @Column(unique = true, nullable = false, length = 255)
    private String email;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private SubscriptionTier subscriptionTier=SubscriptionTier.FREE;

    //Stripe Integration Fields
    @Column(length = 50)
    private String stripeCustomerId;

    @Column(length = 50)
    private String stripeSubscriptionId;

    //Timestamps
    @Builder.Default
    @Column(nullable = false)
    private LocalDateTime createdAt=LocalDateTime.now();

    @Builder.Default
    private LocalDateTime subscriptionStartdate=LocalDateTime.now();

    private LocalDateTime subscriptionEndDate;

    // Account Status
    @Builder.Default
    private boolean active =true;

    @Builder.Default
    private boolean emailVerified =false;

    // Usage Tracking
    
}
