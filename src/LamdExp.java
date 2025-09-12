
    interface Ld{
        void show(String i);
    }


    public class LamdExp {
        public static void main(String[] args) {
            Ld ld=(i) -> System.out.println("Hello "+i);
            ld.show("Navin");
        }


    }

