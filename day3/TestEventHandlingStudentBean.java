import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TestEventHandlingStudentBean {
    public static void main(String[] args) {

        // Create EventHandlingStudentBean object
        EventHandlingStudentBean student = new EventHandlingStudentBean();

        // Display initial name
        System.out.println("Initial Name: " + student.getName());

        // Register a listener
        student.addPropertyChangeListener(new PropertyChangeListener() {
                @Override
                public void propertyChange(PropertyChangeEvent event) {
                    System.out.println("\nProperty Changed!");
                    System.out.println("Property Name: " + event.getPropertyName());
                    System.out.println( "Old Value: " + event.getOldValue());
                    System.out.println("New Value: " + event.getNewValue());
                }
            }
        );

        // Change the student's name
        student.setName("Hari");

        // Display updated name
        System.out.println("\nCurrent Name: " + student.getName());
    }
}
