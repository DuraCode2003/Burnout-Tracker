package duranka.bt.core.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String universityId;

    // Baseline Metrics (populated after 14 days of CheckIns)
    private Double baselineEnergy;
    private Double baselineMood;
    private Double baselineSleep;

    private boolean baselineEstablished = false;

    // Constructors
    public Student() {
    }

    public Student(String email, String passwordHash, String universityId) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.universityId = universityId;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getUniversityId() {
        return universityId;
    }

    public void setUniversityId(String universityId) {
        this.universityId = universityId;
    }

    public Double getBaselineEnergy() {
        return baselineEnergy;
    }

    public void setBaselineEnergy(Double baselineEnergy) {
        this.baselineEnergy = baselineEnergy;
    }

    public Double getBaselineMood() {
        return baselineMood;
    }

    public void setBaselineMood(Double baselineMood) {
        this.baselineMood = baselineMood;
    }

    public Double getBaselineSleep() {
        return baselineSleep;
    }

    public void setBaselineSleep(Double baselineSleep) {
        this.baselineSleep = baselineSleep;
    }

    public boolean isBaselineEstablished() {
        return baselineEstablished;
    }

    public void setBaselineEstablished(boolean baselineEstablished) {
        this.baselineEstablished = baselineEstablished;
    }
}
