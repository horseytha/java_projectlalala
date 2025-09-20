package entities;

import java.time.LocalDate;
import java.util.List;

public class Bill {
    private static int nextId = 1;
    private int id;
    private int clientId;
    private List<Integer> treatmentIds;
    private double totalAmount;
    private LocalDate billDate;
    private boolean paid;

    public Bill(int clientId, List<Integer> treatmentIds, double totalAmount, LocalDate billDate) {
        this.id = nextId++;
        this.clientId = clientId;
        this.treatmentIds = treatmentIds;
        this.totalAmount = totalAmount;
        this.billDate = billDate;
        this.paid = false;
    }

    public int getId() { return id; }
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public List<Integer> getTreatmentIds() { return treatmentIds; }
    public void setTreatmentIds(List<Integer> treatmentIds) { this.treatmentIds = treatmentIds; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public LocalDate getBillDate() { return billDate; }
    public void setBillDate(LocalDate billDate) { this.billDate = billDate; }
    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }

    @Override
    public String toString() {
        return "Bill{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", treatmentIds=" + treatmentIds +
                ", totalAmount=" + totalAmount +
                ", billDate=" + billDate +
                ", paid=" + paid +
                '}';
    }
}
