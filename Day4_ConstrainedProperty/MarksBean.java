
import java.beans.VetoableChangeSupport;
import java.beans.VetoableChangeListener;
import java.beans.PropertyVetoException;

public class MarksBean {
    private int marks;
    private VetoableChangeSupport support;

    public MarksBean() {
        marks = 70;
        support = new VetoableChangeSupport(this);
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int newMarks) throws PropertyVetoException {
        int oldMarks = this.marks;

        // Ask listeners before changing the value
        support.fireVetoableChange("marks", oldMarks, newMarks);

        // Update only if no listener vetoes the change
        this.marks = newMarks;
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        support.addVetoableChangeListener(listener);
    }

    public void removeVetoableChangeListener(VetoableChangeListener listener) {
        support.removeVetoableChangeListener(listener);
    }
}
