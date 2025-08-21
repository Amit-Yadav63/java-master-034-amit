public class Inheritetd_class_to_be_inherited extends Student_by_Inheriteance{
    public int roll_no;

    public Inheritetd_class_to_be_inherited(String adress, int roll_no) {
        super(adress);
        this.roll_no = roll_no;
    }

    public void roll(){
        System.out.println("The roll is"+roll_no);
    }
}
