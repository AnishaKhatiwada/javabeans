public class TestProperty {

    public static void main(String[] args) {

        PropertyBean bean = new PropertyBean();

        // Simple property
        bean.setName("Anita");

        // Read-only property
        System.out.println("College: " + bean.getCollege());

        // Write-only property
        bean.setPassword("abc123");
        System.out.println("Password has been set.");

        // Boolean property
        bean.setActive(true);
        System.out.println("Active: " + bean.isActive());

        // Indexed property
        bean.setSubjects(0, "Java");
        bean.setSubjects(1, "Database");
        bean.setSubjects(2, "Networking");

        System.out.println("Name: " + bean.getName());

        System.out.println("Subjects:");
        System.out.println(bean.getSubjects(0));
        System.out.println(bean.getSubjects(1));
        System.out.println(bean.getSubjects(2));
    }
}