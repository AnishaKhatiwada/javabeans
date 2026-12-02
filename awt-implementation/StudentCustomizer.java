import java.awt.*;
import java.awt.event.*;
import java.beans.Customizer;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class StudentCustomizer extends Panel
        implements Customizer {

    private StudentBean student;

    private TextField idField;
    private TextField nameField;
    private TextField courseField;

    private PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public StudentCustomizer() {

        setLayout(new GridLayout(4, 2, 5, 5));

        add(new Label("Student ID:"));
        idField = new TextField(20);
        add(idField);

        add(new Label("Student Name:"));
        nameField = new TextField(20);
        add(nameField);

        add(new Label("Course:"));
        courseField = new TextField(20);
        add(courseField);

        Button updateButton = new Button("Update");
        add(updateButton);

        updateButton.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        if (student != null) {

                            try {

                                int oldId = student.getId();
                                String oldName = student.getName();
                                String oldCourse = student.getCourse();

                                student.setId(
                                        Integer.parseInt(idField.getText())
                                );

                                student.setName(nameField.getText());

                                student.setCourse(courseField.getText());

                                support.firePropertyChange(
                                        "student",
                                        null,
                                        student
                                );

                                System.out.println(
                                        "Student information updated."
                                );

                                System.out.println(
                                        "Old ID: " + oldId
                                );

                                System.out.println(
                                        "Old Name: " + oldName
                                );

                                System.out.println(
                                        "Old Course: " + oldCourse
                                );

                            } catch (NumberFormatException ex) {

                                System.out.println(
                                        "Please enter a valid student ID."
                                );
                            }
                        }
                    }
                }
        );
    }

    // Set the bean to be customized
    @Override
    public void setObject(Object object) {

        student = (StudentBean) object;

        idField.setText(
                String.valueOf(student.getId())
        );

        nameField.setText(student.getName());

        courseField.setText(student.getCourse());
    }

    // Register property change listener
    @Override
    public void addPropertyChangeListener(
            PropertyChangeListener listener) {

        support.addPropertyChangeListener(listener);
    }

    // Remove property change listener
    @Override
    public void removePropertyChangeListener(
            PropertyChangeListener listener) {

        support.removePropertyChangeListener(listener);
    }
}