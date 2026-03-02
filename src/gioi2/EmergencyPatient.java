package gioi2;

public class EmergencyPatient implements Comparable<EmergencyPatient>{
    private String id;
    private String name;
    private int priority;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getName() { return name; }
    public int getPriority() { return priority; }

    @Override
    public int compareTo(EmergencyPatient other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        String type = (priority == 1) ? "CẤP CỨU" : "Thường";
        return String.format("[%s] ID: %s | Tên: %s", type, id, name);
    }
}
