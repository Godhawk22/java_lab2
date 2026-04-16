/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

/**
 *
 * @author Oleg
 */
public class RecIntegral {
    private double a;
    private double b;
    private double h;
    private Double result;   // может быть null

    public RecIntegral(double a, double b, double h) {
        this.a = a;
        this.b = b;
        this.h = h;
    }

    public void calculate() {
        result = IntegralCalculator.integrateTan(a, b, h);
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getH() { return h; }
    public Double getResult() { return result; }

    public void setA(double a) { this.a = a; }
    public void setB(double b) { this.b = b; }
    public void setH(double h) { this.h = h; }
}
