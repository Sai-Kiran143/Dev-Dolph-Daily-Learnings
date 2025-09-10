class Up{
    public void show(){
        System.out.println("In Show");
    }
}
class Down extends Up{
    public void show1(){
        System.out.println("In Show1");
    }
}
public class UpDownCast {
    public static void main(String[] args) {
        Up obj=new Down();//Upcasting that means creating object of child class and giving type of Parent but here we no need to mention it does automitacally.For understanding i mentioned (Up)
        obj.show();//now it shows only show method not show1 because we upcasted and the reference type is of Up.So parent method is only Visible
        Down down=(Down) obj;//downcasting using reference variable of Type Parent and Castin it into Down i.e child
        down.show1();
    }


}
