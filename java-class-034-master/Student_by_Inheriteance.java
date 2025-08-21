public class Student_by_Inheriteance {
    public Student_by_Inheriteance(String adress) {
        Adress = adress;
    }

    protected String Adress;

    public void rollno(){
        System.out.println("The Adress is"+Adress);
    }
}
