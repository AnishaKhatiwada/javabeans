
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class EventHandlingStudentBean {
    private String name;

    // Helper class for managing property change listeners
    private PropertyChangeSupport support;

    // Constructor
    public EventHandlingStudentBean() {
        name = "Ram";
        support = new PropertyChangeSupport(this);
    }

    // Getter method
    public String getName() {
        return name;
    }

    // Setter method
    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        // Notify listeners about the change
        support.firePropertyChange("name", oldName, newName);
    }

    // Register a listener
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    // Remove a listener
    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
}
