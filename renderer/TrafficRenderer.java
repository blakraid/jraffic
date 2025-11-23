package renderer;

import controller.TrafficController;
import model.Car;
import model.Light;
import model.Turns;
import module.Config;
import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;

public class TrafficRenderer {
    private final int windowWidth;
    private final int windowHeight;

    public TrafficRenderer(int width, int height) {
        this.windowWidth = width;
        this.windowHeight = height;
    }

    public void render(Graphics2D g2d, TrafficController controller) {
        drawBackground(g2d);
        drawRoads(g2d);
        drawLights(g2d, controller);
        drawCars(g2d, controller);
        drawStats(g2d, controller);
        drawGuide(g2d);
    }

    private void drawBackground(Graphics2D g2d) {
        Point2D center = new Point2D.Float(windowWidth / 2f, windowHeight / 2f);
        float radius = windowWidth / 1.5f;
        float[] dist = {0.0f, 1.0f};
        Color[] colors = {new Color(25, 25, 45), new Color(15, 15, 30)};
        RadialGradientPaint p = new RadialGradientPaint(center, radius, dist, colors);
        g2d.setPaint(p);
        g2d.fillRect(0, 0, windowWidth, windowHeight);
    }

    private void drawRoads(Graphics2D g2d) {
        int centerX = windowWidth / 2, centerY = windowHeight / 2;
        int roadWidthInt = (int) Config.ROAD_WIDTH;

        g2d.setColor(Color.GRAY);
        g2d.fillRect(0, centerY - roadWidthInt / 2, windowWidth, roadWidthInt);
        g2d.fillRect(centerX - roadWidthInt / 2, 0, roadWidthInt, windowHeight);

        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(0, centerY - roadWidthInt / 2, centerX - roadWidthInt / 2, centerY - roadWidthInt / 2);
        g2d.drawLine(centerX + roadWidthInt / 2, centerY - roadWidthInt / 2, windowWidth, centerY - roadWidthInt / 2);
        g2d.drawLine(0, centerY + roadWidthInt / 2, centerX - roadWidthInt / 2, centerY + roadWidthInt / 2);
        g2d.drawLine(centerX + roadWidthInt / 2, centerY + roadWidthInt / 2, windowWidth, centerY + roadWidthInt / 2);
        g2d.drawLine(centerX - roadWidthInt / 2, 0, centerX - roadWidthInt / 2, centerY - roadWidthInt / 2);
        g2d.drawLine(centerX - roadWidthInt / 2, centerY + roadWidthInt / 2, centerX - roadWidthInt / 2, windowHeight);
        g2d.drawLine(centerX + roadWidthInt / 2, 0, centerX + roadWidthInt / 2, centerY - roadWidthInt / 2);
        g2d.drawLine(centerX + roadWidthInt / 2, centerY + roadWidthInt / 2, centerX + roadWidthInt / 2, windowHeight);

        drawLaneMarkings(g2d);
    }

    private void drawLaneMarkings(Graphics2D g2d) {
        int centerX = windowWidth / 2, centerY = windowHeight / 2;
        int intersectionStartX = (int) (centerX - Config.ROAD_WIDTH / 2);
        int intersectionEndX = (int) (centerX + Config.ROAD_WIDTH / 2);
        int intersectionStartY = (int) (centerY - Config.ROAD_WIDTH / 2);
        int intersectionEndY = (int) (centerY + Config.ROAD_WIDTH / 2);

        g2d.setColor(Color.YELLOW);
        Stroke dashed = new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{20, 15}, 0);
        g2d.setStroke(dashed);

        g2d.drawLine(0, centerY, intersectionStartX, centerY);
        g2d.drawLine(intersectionEndX, centerY, windowWidth, centerY);
        g2d.drawLine(centerX, 0, centerX, intersectionStartY);
        g2d.drawLine(centerX, intersectionEndY, centerX, windowHeight);
    }

    private void drawLights(Graphics2D g2d, TrafficController controller) {
        for (Light light : controller.getLights()) {
            g2d.setColor(Color.BLACK);
            g2d.fill(new RoundRectangle2D.Double(light.x, light.y, Config.INTERSECTION_SIZE, Config.INTERSECTION_SIZE, 10, 10));

            Color redOff = new Color(40, 0, 0), greenOff = new Color(0, 40, 0);
            Color redOn = Color.RED, greenOn = new Color(50, 205, 50);

            Color redColor = light.isGreen ? redOff : redOn;
            Color greenColor = light.isGreen ? greenOn : greenOff;

            if (light.dirX != 0) {
                g2d.setColor(redColor); 
                g2d.fillOval((int) light.x + 8, (int) light.y + 17, 15, 15);
                g2d.setColor(greenColor); 
                g2d.fillOval((int) light.x + 27, (int) light.y + 17, 15, 15);
            } else {
                g2d.setColor(redColor); 
                g2d.fillOval((int) light.x + 17, (int) light.y + 8, 15, 15);
                g2d.setColor(greenColor); 
                g2d.fillOval((int) light.x + 17, (int) light.y + 27, 15, 15);
            }
        }
    }

    private void drawCars(Graphics2D g2d, TrafficController controller) {
        double carSize = Config.INTERSECTION_SIZE * Config.CAR_SCALE_FACTOR;
        double offset = (Config.INTERSECTION_SIZE - carSize) / 2.0;

        for (Car car : controller.getCars()) {
            Color carColor;
            switch (car.turn) {
                case FORWARD: carColor = new Color(30, 144, 255); break;
                case LEFT:    carColor = Color.ORANGE; break;
                case RIGHT:   carColor = new Color(153, 50, 204); break;
                default:      carColor = Color.WHITE;
            }

            double drawX = car.x + offset;
            double drawY = car.y + offset;

            g2d.setColor(carColor);
            g2d.fill(new RoundRectangle2D.Double(drawX, drawY, carSize, carSize, 15, 15));
            g2d.setColor(new Color(255, 255, 255, 70));
            g2d.fill(new RoundRectangle2D.Double(drawX + 5, drawY + 5, carSize - 10, carSize - 25, 10, 10));
            g2d.setColor(carColor.darker());
            g2d.setStroke(new BasicStroke(2));
            g2d.draw(new RoundRectangle2D.Double(drawX, drawY, carSize, carSize, 15, 15));
        }
    }

    private void drawStats(Graphics2D g2d, TrafficController controller) {
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fill(new RoundRectangle2D.Double(10, 10, 200, 85, 15, 15));

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 14));

        long elapsedNanos = System.nanoTime() - controller.getSimulationStartTime();
        long elapsedSeconds = elapsedNanos / 1_000_000_000;
        long minutes = elapsedSeconds / 60;
        long seconds = elapsedSeconds % 60;
        String uptime = String.format("%02d:%02d", minutes, seconds);

        g2d.drawString("Uptime: " + uptime, 20, 35);
        g2d.drawString("Active Cars: " + controller.getCars().size(), 20, 55);
        g2d.drawString("Total Cars Spawned: " + controller.getTotalCarsSpawned(), 20, 75);
    }

    private void drawGuide(Graphics2D g2d) {
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fill(new RoundRectangle2D.Double(windowWidth - 210, windowHeight - 110, 200, 100, 15, 15));

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2d.drawString("Controls:", windowWidth - 200, windowHeight - 85);
        g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2d.drawString("Arrow Keys: Spawn Car", windowWidth - 200, windowHeight - 65);
        g2d.drawString("R Key: Spawn Random Car", windowWidth - 200, windowHeight - 45);
        g2d.drawString("ESC Key: Exit Simulation", windowWidth - 200, windowHeight - 25);
    }
}