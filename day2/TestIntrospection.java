import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

public class TestIntrospection {
    public static void main(String[] args) {
        try {
            // Get information about StudentBean
            BeanInfo info = Introspector.getBeanInfo(StudentBean.class, Object.class);

            // Get all property descriptors
            PropertyDescriptor[] properties = info.getPropertyDescriptors();

            System.out.println("Properties of StudentBean:");
            System.out.println("--------------------------");

            // Display property information
            for (PropertyDescriptor property : properties) {
                System.out.println("Property Name: " + property.getName());
                System.out.println("Data Type: " + property.getPropertyType());
                System.out.println("Getter: " + property.getReadMethod());
                System.out.println("Setter: " + property.getWriteMethod());
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}