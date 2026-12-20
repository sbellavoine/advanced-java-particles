package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParticleGenerator {

    private static final int COUNT = 150;
    private static final double RADIUS = 8;
    private static final double SPEED = 150;
    private static final int MAX_ATTEMPTS = 10_000;

    private final Random random;

    public ParticleGenerator(Random random) {
        this.random = random;
    }

    public List<Particle> generate(double width, double height) {
        return generate(COUNT, width, height);
    }

    public List<Particle> generate(int count, double width, double height) {
        List<Particle> particles = new ArrayList<>();
        while (particles.size() < count) {
            particles.add(createFreeParticle(particles, width, height));
        }
        return particles;
    }

    private Particle createFreeParticle(List<Particle> others, double width, double height) {
        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            Particle candidate = createParticle(width, height);
            if (others.stream().noneMatch(other -> other.touches(candidate))) {
                return candidate;
            }
        }
        throw new IllegalStateException("No free spot left for a new particle");
    }

    private Particle createParticle(double width, double height) {
        double x = RADIUS + random.nextDouble() * (width - 2 * RADIUS);
        double y = RADIUS + random.nextDouble() * (height - 2 * RADIUS);
        double angle = random.nextDouble() * 2 * Math.PI;
        double hue = random.nextDouble() * 360;
        return new Particle(x, y, SPEED * Math.cos(angle), SPEED * Math.sin(angle), RADIUS, hue);
    }
}
