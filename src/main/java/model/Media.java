package model;

public class Media {

    private double a;
    private double b;
    private double c;

    public Media() {
    }

    public Media(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public void setA(double a) {
        this.a = a;

    }

    public void setB(double b) {
        this.b = b;
    }

    public void setC(double c) {
        this.c = c;
    }
    
    public double getMedia(){
        return ((a + b + c) /3);
    }
}
