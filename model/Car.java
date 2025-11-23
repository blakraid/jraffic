package model;

public class Car {
    public double x;
    public double y;
    public double dirX;
    public double dirY;
    public Turns turn;
    public boolean turned;

    public Car(double x, double y, double dirX, double dirY, Turns turn) {
        this.x = x;
        this.y = y;
        this.dirX = dirX;
        this.dirY = dirY;
        this.turn = turn;
        this.turned = false;
    }
}