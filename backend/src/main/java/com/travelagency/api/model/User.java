package com.travelagency.api.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document("users")
public class User {
    @Id
    private String id;
    @NotBlank
    private String name;
    @Email
    @Indexed(unique = true)
    private String email;
    @NotBlank
    private String password;
    private String phone;
    private Role role = Role.CUSTOMER;
    private List<String> favoriteDestinations = new ArrayList<>();
    @CreatedDate
    private Instant createdAt = Instant.now();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public List<String> getFavoriteDestinations() { return favoriteDestinations; }
    public void setFavoriteDestinations(List<String> favoriteDestinations) { this.favoriteDestinations = favoriteDestinations; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
