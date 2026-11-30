/**
 * questa classe gestisce le proprietà del rettangolo su piano
 */
package FigureGeometriche;

/**
 *
 * @author mdt
 */

public class Rettangolo {
    public double alt;
    private double largh;
    private double area;
    
    public Rettangolo(){
        this.alt = 10;
        this.largh = 20;
    }

    public double getAlt() {
        return alt;
    }

    public void setAlt(double alt) {
        this.alt = alt;
    }

    public double getLargh() {
        return largh;
    }

    public void setLargh(double largh) {
        this.largh = largh;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }
    
    
}
