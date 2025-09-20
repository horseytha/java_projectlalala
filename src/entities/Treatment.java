package entities;
import java.time.LocalDate;

public class Treatment {
    private static int nextId = 1;
    private int id;
    private int petId;
    private String description;
    private LocalDate treatmentDate;
    private double cost;

    public Treatment(int petId, String description, LocalDate treatmentDate, double cost) {
        this.id = nextId++;
        this.petId = petId;
        this.description = description;
        this.treatmentDate = treatmentDate;
        this.cost = cost;
    }

    public int getId() { return id; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getTreatmentDate() { return treatmentDate; }
    public void setTreatmentDate(LocalDate treatmentDate) { this.treatmentDate = treatmentDate; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    @Override
    public String toString() {
        return "Treatment{" +
                "id=" + id +
                ", petId=" + petId +
                ", description='" + description + '\'' +
                ", treatmentDate=" + treatmentDate +
                ", cost=" + cost +
                '}';
    }
}
