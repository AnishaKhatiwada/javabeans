public class TestStudent {

    public static void main(String[] args) {

        // Creating JavaBean object
        StudentBean student = new StudentBean();

        // Setting values using setter methods
        student.setId(101);
        student.setName("Ram");
        student.setFaculty("BCA");

        // Getting values using getter methods
        System.out.println("Student Details");
        System.out.println("-------------------");

        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Faculty: " + student.getFaculty());
    }
}