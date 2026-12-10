package com.example.crud;


import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="customers")
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=100) private String name;
    @Column(nullable=false, unique=true, length=255) private String email;
    @Column(length=30) private String phone;
    @Column(name="created_at", updatable=false, columnDefinition="timestamp default current_timestamp")
    private LocalDateTime createdAt;
    @PrePersist void timestamp() { if (createdAt == null) createdAt=LocalDateTime.now().withNano(0); }
    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime value) { this.createdAt = value; }
}
