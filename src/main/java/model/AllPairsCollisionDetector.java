package model;

import java.util.List;

public class AllPairsCollisionDetector implements CollisionDetector {

    @Override
    public void resolveCollisions(List<Particle> particles) {
        for (int i = 0; i < particles.size(); i++) {
            for (int j = i + 1; j < particles.size(); j++) {
                particles.get(i).bounceWith(particles.get(j));
            }
        }
    }
}
