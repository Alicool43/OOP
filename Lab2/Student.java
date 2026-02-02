package Lab2;

public class Student {
    
    private String name;
    private String id;
    private int yearOfStudy;


    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.yearOfStudy = 3; 
    }

  
    public String getName() {
        return name;
    }


    public String getId() {
        return id;
    }


    public int getYearOfStudy() {
        return yearOfStudy;
    }

 
    public void incrementYear() {
        this.yearOfStudy++;
    }

   
    public static void main(String[] args) {
      
        Student student1 = new Student("Alikhan", "24B030009");

        System.out.println("Students Name: " + student1.getName());
        System.out.println("Student ID: " + student1.getId());
        System.out.println("Current course: " + student1.getYearOfStudy());

     
        student1.incrementYear();
        System.out.println("After transfering to another course: " + student1.getYearOfStudy());
    }
}