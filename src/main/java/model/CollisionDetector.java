package model;

import java.util.List;

public interface CollisionDetector {

    void resolveCollisions(List<Particle> particles);
}
