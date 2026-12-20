package model;

public class Particle {

    private double x;
    private double y;
    private double speedX;
    private double speedY;
    private final double radius;
    private final double hue;

    public Particle(double x, double y, double speedX, double speedY, double radius, double hue) {
        this.x = x;
        this.y = y;
        this.speedX = speedX;
        this.speedY = speedY;
        this.radius = radius;
        this.hue = hue;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getSpeedX() {
        return speedX;
    }

    public double getSpeedY() {
        return speedY;
    }

    public double getRadius() {
        return radius;
    }

    public double getHue() {
        return hue;
    }

    public void move(double seconds, double width, double height) {
        x += speedX * seconds;
        y += speedY * seconds;

        if (x - radius < 0) {
            x = radius;
            speedX = Math.abs(speedX);
        } else if (x + radius > width) {
            x = width - radius;
            speedX = -Math.abs(speedX);
        }
        if (y - radius < 0) {
            y = radius;
            speedY = Math.abs(speedY);
        } else if (y + radius > height) {
            y = height - radius;
            speedY = -Math.abs(speedY);
        }
    }

    public boolean touches(Particle other) {
        double dx = other.x - x;
        double dy = other.y - y;
        double minDistance = radius + other.radius;
        return dx * dx + dy * dy < minDistance * minDistance;
    }

    public void bounceWith(Particle other) {
        if (!touches(other)) {
            return;
        }
        double dx = other.x - x;
        double dy = other.y - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance == 0) {
            return;
        }
        double nx = dx / distance;
        double ny = dy / distance;

        double relativeSpeed = (other.speedX - speedX) * nx + (other.speedY - speedY) * ny;
        if (relativeSpeed >= 0) {
            return;
        }

        speedX += relativeSpeed * nx;
        speedY += relativeSpeed * ny;
        other.speedX -= relativeSpeed * nx;
        other.speedY -= relativeSpeed * ny;
    }
}
