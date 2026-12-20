package view;

import model.Particle;
import model.World;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class WorldRenderer {

    private static final Color BACKGROUND = Color.rgb(12, 12, 20);

    private final GraphicsContext graphics;

    public WorldRenderer(GraphicsContext graphics) {
        this.graphics = graphics;
    }

    public void draw(World world) {
        graphics.setFill(BACKGROUND);
        graphics.fillRect(0, 0, world.getWidth(), world.getHeight());
        world.getParticles().forEach(this::drawParticle);
    }

    private void drawParticle(Particle particle) {
        double r = particle.getRadius();
        graphics.setFill(Color.hsb(particle.getHue(), 0.75, 0.95));
        graphics.fillOval(particle.getX() - r, particle.getY() - r, 2 * r, 2 * r);
    }
}
