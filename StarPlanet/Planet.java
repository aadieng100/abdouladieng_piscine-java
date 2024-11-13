import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;

    public Planet() {
        super();
        this.centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star centerStar) {
        super(name, x, y, z);
        this.centerStar = centerStar;
    }

    public Star getCenterStar() {
        return this.centerStar;
    }

    public void setCenterStar(Star centerStar) {
        this.centerStar = centerStar;
    }

    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Planet that = (Planet) obj;
        return Objects.equals(this.centerStar, that.centerStar);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), centerStar);
    }

    public String toString() {
        double distanceWithCenterStar = CelestialObject.getDistanceBetween(this, this.centerStar);
        return String.format("%s circles around %s at the %.3f AU" , this.getName(), this.centerStar.getName(), distanceWithCenterStar);
    }
}
