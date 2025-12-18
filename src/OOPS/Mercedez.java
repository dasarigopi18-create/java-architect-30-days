package OOPS;

public class Mercedez extends Vehicle{

    public boolean hasSunRoof;

    public Mercedez(String brand, String model, int year, boolean hasSunRoof) {
        super(brand, model, year);
        this.hasSunRoof = hasSunRoof;
    }

    public void openSunroof() {
        if(hasSunRoof) {
            System.out.println("SunRoof is now Open");
        } else {
            System.out.println("Car doesn't has Sun Roof");
        }
    }
}
