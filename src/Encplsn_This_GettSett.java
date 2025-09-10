class Human{
    private String name;
    private int id;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
}
public class Encplsn_This_GettSett {
    public static void main(String[] args) {
        Human human=new Human();
        human.setName("Navin");
        human.setId(1);
        System.out.println("Id:"+human.getId());
        System.out.println("Name:"+human.getName());


    }


}
