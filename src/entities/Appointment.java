package entities;

import java.time.LocalDateTime;

public class Appointment {
    private static int nextId = 1;
    private int id;
    private int petId;
    private int clientId;
    private int staffId;
    private LocalDateTime appointmentDateTime;
    private String reason;

    public Appointment(int petId, int clientId, int staffId, LocalDateTime appointmentDateTime, String reason) {
        this.id = nextId++;
        this.petId = petId;
        this.clientId = clientId;
        this.staffId = staffId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
    }

    public int getId() { return id; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", petId=" + petId +
                ", clientId=" + clientId +
                ", staffId=" + staffId +
                ", appointmentDateTime=" + appointmentDateTime +
                ", reason='" + reason + '\'' +
                '}';
    }
}
