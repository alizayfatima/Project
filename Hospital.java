import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Saara hospital ka logic yahan hai
public class Hospital implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<Integer, Doctor> doctors = new HashMap<>();
    private Map<Integer, Patient> patients = new HashMap<>();
    private List<Appointment> appointments = new ArrayList<>();
    private int nextAppointmentId = 1;

    // ---------- Doctors ----------
    public void addDoctor(Doctor d) throws HospitalException {
        if (doctors.containsKey(d.getId())) {
            throw new HospitalException("Is ID ka doctor pehle se maujood hai.");
        }
        doctors.put(d.getId(), d);
    }

    public List<Doctor> searchDoctorsBySpecialization(String text) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctors.values()) {
            if (d.getSpecialization().toLowerCase().contains(text.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors.values());
    }

    // ---------- Patients ----------
    public void addPatient(Patient p) throws HospitalException {
        if (patients.containsKey(p.getId())) {
            throw new HospitalException("Is ID ka patient pehle se maujood hai.");
        }
        patients.put(p.getId(), p);
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients.values());
    }

    // ---------- Appointments ----------
    public Appointment bookAppointment(int doctorId, int patientId, String date) throws HospitalException {
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor nahi mila.");
        }
        if (!patients.containsKey(patientId)) {
            throw new HospitalException("Patient nahi mila.");
        }
        // ek doctor ki ek din mein ek hi appointment (sirf BOOKED wali count hoti hai)
        for (Appointment a : appointments) {
            if (a.getDoctorId() == doctorId && a.getDate().equals(date)
                    && a.getStatus() == AppointmentStatus.BOOKED) {
                throw new HospitalException("Doctor us din pehle se booked hai.");
            }
        }
        Appointment appt = new Appointment(nextAppointmentId, doctorId, patientId, date, doctor.getFee());
        nextAppointmentId++;
        appointments.add(appt);
        return appt;
    }

    private Appointment findAppointment(int id) throws HospitalException {
        for (Appointment a : appointments) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new HospitalException("Appointment nahi mili.");
    }

    public void cancelAppointment(int id) throws HospitalException {
        Appointment a = findAppointment(id);
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            throw new HospitalException("Sirf BOOKED appointment cancel ho sakti hai.");
        }
        a.setStatus(AppointmentStatus.CANCELLED);
    }

    public void completeAppointment(int id) throws HospitalException {
        Appointment a = findAppointment(id);
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            throw new HospitalException("Sirf BOOKED appointment complete ho sakti hai.");
        }
        a.setStatus(AppointmentStatus.COMPLETED);
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }

    // ---------- Report ----------
    public double totalRevenue() {
        double total = 0;
        for (Appointment a : appointments) {
            total += a.calculateBill();
        }
        return total;
    }
}

class HospitalException extends Exception {
    private static final long serialVersionUID = 1L;

    public HospitalException(String message) {
        super(message);
    }
}