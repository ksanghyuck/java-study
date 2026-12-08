package poly.car0;

public class CarMain0 {

    public static void main(String[] args) {
        Driver driver = new Driver();
        K3Car k3Car = new K3Car();

        driver.setK3Car(k3Car);
        driver.drive();

        //추가
        Moder3Car moder3Car = new Moder3Car();
        driver.setK3Car(null);
        driver.setModer3Car(moder3Car);
        driver.drive();
    }
}
