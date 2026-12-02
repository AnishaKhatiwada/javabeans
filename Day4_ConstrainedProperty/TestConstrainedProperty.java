
import java.beans.PropertyChangeEvent;
import java.beans.VetoableChangeListener;
import java.beans.PropertyVetoException;

public class TestConstrainedProperty {
    public static void main(String[] args) {
        MarksBean student = new MarksBean();

        System.out.println("Initial Marks: " + student.getMarks());

        // Register a listener
        student.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent event) throws PropertyVetoException {
                    int newMarks = (Integer) event.getNewValue();
                    System.out.println("\nChecking new marks: " + newMarks);

                    if (newMarks < 0 || newMarks > 100) {
                        throw new PropertyVetoException(
                            "Marks must be between 0 and 100",
                            event
                        );
                    }
                    System.out.println("Marks accepted!");
                }
            }
        );

        // First attempt: valid marks
        try {
            student.setMarks(85);
            System.out.println("Updated Marks: " + student.getMarks());
        } catch (PropertyVetoException e) {
            System.out.println("Change rejected: " + e.getMessage());
        }

        // Second attempt: invalid marks
        try {
            student.setMarks(120);
            System.out.println("Updated Marks: " + student.getMarks());

        } catch (PropertyVetoException e) {
            System.out.println("Change rejected: " + e.getMessage());
        }

        System.out.println("\nFinal Marks: " + student.getMarks());
    }
}
