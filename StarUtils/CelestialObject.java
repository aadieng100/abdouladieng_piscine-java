// package StarConstructors;

import java.util.Objects;

public class CelestialObject {
    public double x;
    public double y;
    public double z;
    public String name;


    public static double KM_IN_ONE_AU = 150_000_000;


    public CelestialObject() {
        this.name = "Soleil";
    }

    public CelestialObject(String name, double x, double y, double z) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getZ() {
        return z;
    }
    public String getName() {
        return name;
    }

    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
    public void setZ(double z) {
        this.z = z;
    }
    public void setName(String name) {
        this.name = name;
    }

    public static double getDistanceBetween(CelestialObject obj1, CelestialObject obj2) {
        double dx = obj1.getX() - obj2.getX();
        double dy = obj1.getY() - obj2.getY();
        double dz = obj1.getZ() - obj2.getZ();
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static double getDistanceBetweenInKm(CelestialObject obj1, CelestialObject obj2) {
        return getDistanceBetween(obj1, obj2) * KM_IN_ONE_AU;
    }

    public String toString() {
        String s = String.format("%s is positioned at (%.3f, %.3f, %.3f)", this.name, this.x, this.y, this.z);
        System.out.println(s);
        return s;
    }

    public boolean equals(CelestialObject obj) {
        if (obj == null) {return false;}
        return Objects.equals(this.name, obj.name) && Objects.equals(this.x, obj.x) && this.y == obj.y && this.z == obj.z ;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.x, this.y, this.z);
    }
}