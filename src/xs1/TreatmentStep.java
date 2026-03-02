package xs1;

public class TreatmentStep {
    private String description;
    private String time;

    public String getDescription() {
        return description;
    }

    public String getTime() {
        return time;
    }

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s", time, description);
    }
}
