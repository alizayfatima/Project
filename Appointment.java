
import java.io.Serializable;

public class Appointment implements Serializable, Billable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int doctorId;
    private int patientId;
    private String date; // format: 2026-12-20
    private double fee; // booking ke waqt doctor ki fee save hoti hai
    private AppointmentStatus status;

    public Appointment(int id, int doctorId, int patientId, String date, double fee) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.date = date;
        this.fee = fee;
        this.status = AppointmentStatus.BOOKED;
    }

    public int getId() {
        return id;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDate() {
        return date;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public double calculateBill() {
        if (status == AppointmentStatus.COMPLETED) {
            return fee;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Appointment #" + id + " | Doctor #" + doctorId + " | Patient #" + patientId
                + " | " + date + " | " + status;
    }
}