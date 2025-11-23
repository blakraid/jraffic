package model;

public class Light {
    public double x;
    public double y;
    public double dirX;
    public double dirY;
    public boolean isGreen;

    public Light(double x, double y, double dirX, double dirY) {
        this.x = x;
        this.y = y;
        this.dirX = dirX;
        this.dirY = dirY;
        this.isGreen = false;
    }
}