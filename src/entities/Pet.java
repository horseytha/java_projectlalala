package entities;
import java.time.LocalDate;

public class Pet {
    private static int nextId = 1;
    private int id;
    private String name;
    private String species;
    private String breed;
    private LocalDate birthDate;
    private int ownerId;

    public Pet(String name, String species, String breed, LocalDate birthDate, int ownerId) {
        this.id = nextId++;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.birthDate = birthDate;
        this.ownerId = ownerId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public int getOwnerId() { return ownerId; }

    @Override
    public String toString() {
        return "Pet{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", breed='" + breed + '\'' +
                ", birthDate=" + birthDate +
                ", ownerId=" + ownerId +
                '}';
    }
}
