public class CreateBean {
   private String name;
   private int age;
   private boolean isActive;
   private String collegeName = "MorganCollege";

   public CreateBean() {}
   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public int getAge() {
      return age;
   }

   public void setAge(int ages) {
      this.age = ages;
   }

   public boolean getIsActive() {
      return isActive;
   }

   public void setIsActive(boolean active) {
      this.isActive = active;
   }

   public String getCollegeName() {
      return collegeName;
   }

}