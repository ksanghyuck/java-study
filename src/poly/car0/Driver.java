package poly.car0;

public class Driver {

    private K3Car k3Car;
    private Moder3Car moder3Car;

    public void setK3Car(K3Car k3Car) {
        this.k3Car = k3Car;
    }

    public void setModer3Car(Moder3Car moder3Car) {
        this.moder3Car = moder3Car;
    }

    public void drive() {
        if (k3Car != null) {
            System.out.println("자동차를 운전합니다.");
            k3Car.startEngine();
            k3Car.pressAccelerator();
            k3Car.offEngine();
        } else if (moder3Car != null){
            System.out.println("자동차를 운전합니다.");
            moder3Car.startEngine();
            moder3Car.pressAccelerator();
            moder3Car.offEngine();
        }


    }
}
