package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

class WorldTest {

    private static final double WIDTH = 1920;
    private static final double HEIGHT = 1080;
    private static final double STEP = 1.0 / 60;

    private World randomWorld() {
        return new World(WIDTH, HEIGHT, new ParticleGenerator(new Random(42)).generate(WIDTH, HEIGHT));
    }

    @Test
    void headOnCollisionSwapsSpeeds() {
        Particle left = new Particle(100, 100, 100, 0, 8, 0);
        Particle right = new Particle(110, 100, -40, 0, 8, 0);

        left.bounceWith(right);

        assertEquals(-40, left.getSpeedX(), 1e-9);
        assertEquals(100, right.getSpeedX(), 1e-9);
        assertEquals(0, left.getSpeedY(), 1e-9);
        assertEquals(0, right.getSpeedY(), 1e-9);
    }

    @Test
    void generatedParticlesAreFreeAndAtTheRightSpeed() {
        List<Particle> particles = randomWorld().getParticles();

        assertEquals(150, particles.size());
        for (int i = 0; i < particles.size(); i++) {
            Particle p = particles.get(i);
            assertEquals(150, Math.hypot(p.getSpeedX(), p.getSpeedY()), 1e-9);
            for (int j = i + 1; j < particles.size(); j++) {
                assertFalse(p.touches(particles.get(j)));
            }
        }
    }

    @Test
    void particlesStayInsideAfterThousandSteps() {
        World world = randomWorld();
        for (int i = 0; i < 1000; i++) {
            world.step(STEP);
        }

        assertEquals(150, world.getParticles().size());
        assertTrue(world.getParticles().stream().allMatch(p ->
                p.getX() - p.getRadius() >= 0 && p.getX() + p.getRadius() <= WIDTH
                        && p.getY() - p.getRadius() >= 0 && p.getY() + p.getRadius() <= HEIGHT));
    }

    @Test
    void totalSquaredSpeedIsConserved() {
        World world = randomWorld();
        double before = world.totalSquaredSpeed();
        for (int i = 0; i < 1000; i++) {
            world.step(STEP);
        }

        assertEquals(before, world.totalSquaredSpeed(), before * 1e-9);
    }

    @Test
    void pausedWorldDoesNotMove() {
        World world = new World(WIDTH, HEIGHT, List.of(new Particle(100, 100, 150, 0, 8, 0)));
        world.togglePause();
        world.step(1);

        assertEquals(100, world.getParticles().get(0).getX());
    }
}
