import java.awt.*;
import java.awt.event.*;

public class TestCustomizer {

    public static void main(String[] args) {

        // Create StudentBean object
        StudentBean student = new StudentBean();

        student.setId(101);
        student.setName("Ram");
        student.setCourse("BCA");

        // Create customizer
        StudentCustomizer customizer =
                new StudentCustomizer();

        // Give the bean to the customizer
        customizer.setObject(student);

        // Create AWT Frame
        Frame frame = new Frame("Student Bean Customizer");

        frame.setLayout(new BorderLayout());

        frame.add(customizer, BorderLayout.CENTER);

        frame.setSize(400, 250);

        frame.setLocationRelativeTo(null);

        // Close window when close button is clicked
        frame.addWindowListener(
                new WindowAdapter() {

                    @Override
                    public void windowClosing(WindowEvent e) {

                        frame.dispose();
                    }
                }
        );

        frame.setVisible(true);
    }
}