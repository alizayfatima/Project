public class Doctor extends Person {
    private static final long serialVersionUID = 1L;

    private String specialization;
    private double fee;

    public Doctor(int id, String name, int age, String specialization, double fee) {
        super(id, name, age);
        this.specialization = specialization;
        this.fee = fee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getFee() {
        return fee;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public String toString() {
        return super.toString() + " | " + specialization + " | Fee: " + fee;
    }
}
