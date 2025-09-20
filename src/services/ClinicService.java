package services;

import entities.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class ClinicService {
    private List<Client> clients;
    private List<Pet> pets;
    private List<Appointment> appointments;
    private List<Treatment> treatments;
    private List<Bill> bills;
    private List<Staff> staff;

    public ClinicService() {
        this.clients = new ArrayList<>();
        this.pets = new ArrayList<>();
        this.appointments = new ArrayList<>();
        this.treatments = new ArrayList<>();
        this.bills = new ArrayList<>();
        this.staff = new ArrayList<>();
    }


    public void addClient(String name, String phone, String email) {
        Client client = new Client(name, phone, email);
        clients.add(client);
        System.out.println("Client added: " + client);
    }

    public List<Client> getAllClients() {
        return new ArrayList<>(clients);
    }

    public Optional<Client> findClientById(int id) {
        return clients.stream().filter(c -> c.getId() == id).findFirst();
    }


    public void addPet(int ownerId, String name, String species, String breed, LocalDate birthDate) {
        Optional<Client> client = findClientById(ownerId);
        if (client.isPresent()) {
            Pet pet = new Pet(name, species, breed, birthDate, ownerId);
            pets.add(pet);
            client.get().getPets().add(pet);
            System.out.println("Pet added: " + pet);
        } else {
            System.out.println("Client not found.");
        }
    }

    public List<Pet> getPetsByClientId(int clientId) {
        return pets.stream().filter(p -> p.getOwnerId() == clientId).toList();
    }


    public void scheduleAppointment(int petId, int clientId, int staffId, LocalDateTime dateTime, String reason) {
        if (findClientById(clientId).isPresent() && pets.stream().anyMatch(p -> p.getId() == petId) && staff.stream().anyMatch(s -> s.getId() == staffId)) {
            Appointment appointment = new Appointment(petId, clientId, staffId, dateTime, reason);
            appointments.add(appointment);
            System.out.println("Appointment scheduled: " + appointment);
        } else {
            System.out.println("Invalid client, pet, or staff ID.");
        }
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }


    public void addTreatment(int petId, String description, LocalDate date, double cost) {
        if (pets.stream().anyMatch(p -> p.getId() == petId)) {
            Treatment treatment = new Treatment(petId, description, date, cost);
            treatments.add(treatment);
            System.out.println("Treatment added: " + treatment);
        } else {
            System.out.println("Pet not found.");
        }
    }

    public List<Treatment> getTreatmentsByPetId(int petId) {
        return treatments.stream().filter(t -> t.getPetId() == petId).toList();
    }


    public void generateBill(int clientId, List<Integer> treatmentIds) {
        Optional<Client> client = findClientById(clientId);
        if (client.isPresent()) {
            double total = treatments.stream()
                    .filter(t -> treatmentIds.contains(t.getId()))
                    .mapToDouble(Treatment::getCost)
                    .sum();
            Bill bill = new Bill(clientId, treatmentIds, total, LocalDate.now());
            bills.add(bill);
            System.out.println("Bill generated: " + bill);
        } else {
            System.out.println("Client not found.");
        }
    }

    public List<Bill> getBillsByClientId(int clientId) {
        return bills.stream().filter(b -> b.getClientId() == clientId).toList();
    }


    public void addStaff(String name, String role, String phone, String email) {
        Staff s = new Staff(name, role, phone, email);
        staff.add(s);
        System.out.println("Staff added: " + s);
    }

    public List<Staff> getAllStaff() {
        return new ArrayList<>(staff);
    }
}
