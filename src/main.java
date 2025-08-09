public class main {
    public static void main(String[] args) {
        Engine myEngine=new PetrolEngine();
        Car mycar=new Car(myEngine);
        mycar.drive();
    }
}
