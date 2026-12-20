package model;

import java.util.List;

public class World {

    private final double width;
    private final double height;
    private final List<Particle> particles;
    private final CollisionDetector collisionDetector;
    private boolean paused;

    public World(double width, double height, List<Particle> particles, CollisionDetector collisionDetector) {
        this.width = width;
        this.height = height;
        this.particles = List.copyOf(particles);
        this.collisionDetector = collisionDetector;
    }

    public World(double width, double height, List<Particle> particles) {
        this(width, height, particles, new AllPairsCollisionDetector());
    }

    public void step(double seconds) {
        if (paused) {
            return;
        }
        particles.forEach(particle -> particle.move(seconds, width, height));
        collisionDetector.resolveCollisions(particles);
    }

    public void togglePause() {
        paused = !paused;
    }

    public boolean isPaused() {
        return paused;
    }

    public List<Particle> getParticles() {
        return particles;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double totalSquaredSpeed() {
        return particles.stream()
                .mapToDouble(p -> p.getSpeedX() * p.getSpeedX() + p.getSpeedY() * p.getSpeedY())
                .sum();
    }
}
