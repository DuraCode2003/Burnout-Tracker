package duranka.bt.core.entity;

import duranka.bt.core.enums.WorkloadIntensity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "daily_check_ins")
public class DailyCheckIn {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer energyLevel; // 1-10

    @Column(nullable = false)
    private Integer moodLevel; // 1-10

    @Column(nullable = false)
    private Double hoursSlept;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkloadIntensity workloadIntensity;

    @Column(length = 1000)
    private String notes;

    // Populated by Python NLP service asynchronously
    private Double nlpSentimentScore;

    // E.g., JSON list of tags like ["NEGATIVE_SENTIMENT",
    // "CRISIS_KEYWORD_DETECTED"]
    private String nlpFlags;

    public DailyCheckIn() {
    }

    public DailyCheckIn(Student student, LocalDate date, Integer energyLevel, Integer moodLevel,
            Double hoursSlept, WorkloadIntensity workloadIntensity, String notes) {
        this.student = student;
        this.date = date;
        this.energyLevel = energyLevel;
        this.moodLevel = moodLevel;
        this.hoursSlept = hoursSlept;
        this.workloadIntensity = workloadIntensity;
        this.notes = notes;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(Integer energyLevel) {
        this.energyLevel = energyLevel;
    }

    public Integer getMoodLevel() {
        return moodLevel;
    }

    public void setMoodLevel(Integer moodLevel) {
        this.moodLevel = moodLevel;
    }

    public Double getHoursSlept() {
        return hoursSlept;
    }

    public void setHoursSlept(Double hoursSlept) {
        this.hoursSlept = hoursSlept;
    }

    public WorkloadIntensity getWorkloadIntensity() {
        return workloadIntensity;
    }

    public void setWorkloadIntensity(WorkloadIntensity workloadIntensity) {
        this.workloadIntensity = workloadIntensity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Double getNlpSentimentScore() {
        return nlpSentimentScore;
    }

    public void setNlpSentimentScore(Double nlpSentimentScore) {
        this.nlpSentimentScore = nlpSentimentScore;
    }

    public String getNlpFlags() {
        return nlpFlags;
    }

    public void setNlpFlags(String nlpFlags) {
        this.nlpFlags = nlpFlags;
    }
}
