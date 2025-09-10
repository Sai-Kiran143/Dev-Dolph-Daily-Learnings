public class Car_ClsOb {
    String brand;
    String color;
    int year;
    public void carDetails() {
        System.out.println("Brand:"+brand+" Color:"+color+" Year:"+year);


    }

    public static void main(String[] args) {
        Car_ClsOb carCls_ob =new Car_ClsOb();
        carCls_ob.brand="Tesla";
        carCls_ob.color="Red";
        carCls_ob.year=2024;
        carCls_ob.carDetails();
    }

        }


