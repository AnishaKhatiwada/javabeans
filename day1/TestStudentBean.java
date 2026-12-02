public class TestStudentBean{
    public static void main(String[] args) {
        StudentBean bean = new StudentBean();

        bean.setAge(11);
        System.out.println("Age is: " + bean.getAge());


        System.out.println("Our college name is: "+bean.getCollegeName());
    }

}