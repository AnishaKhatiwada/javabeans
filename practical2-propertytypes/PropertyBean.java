public class PropertyBean {

    // Simple property
    private String name;

    // Read-only property
    private String college = "Bhaktapur Multiple Campus";

    // Write-only property
    private String password;

    // Boolean property
    private boolean active;

    // Indexed property
    private String[] subjects = new String[3];

    // Simple property: getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Read-only property: only getter
    public String getCollege() {
        return college;
    }

    // Write-only property: only setter
    public void setPassword(String password) {
        this.password = password;
    }

    // Boolean property
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Indexed property
    public String getSubjects(int index) {
        return subjects[index];
    }

    public void setSubjects(int index, String subject) {
        subjects[index] = subject;
    }
}