
public class Student {
    private int id;
    private String name;
    private String department;
    private double cgpa;
    private String skills;
    private String placementStatus;
    private String companyPlaced;

    public Student(int id,String name,String department,double cgpa,String skills){
        this.id=id;
        this.name=name;
        this.department=department;
        this.cgpa=cgpa;
        this.skills=skills;
        this.placementStatus="Not Placed";
    }
}
