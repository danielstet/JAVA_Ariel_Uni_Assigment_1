package part4;

import part1.Line;
import part1.Point;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GameEnvironment {

    Collection<Collidable> collidables;


    public GameEnvironment(){
        this.collidables = new ArrayList<>();
    }

   // add the given collidable to the environment.
   public void addCollidable(Collidable c){
        collidables.add(c);
   }

   // Assume an object moving from line.start() to line.end().
   // If this object will not collide with any of the collidables
   // in this collection, return null. Else, return the information
   // about the closest collision that is going to occur.
   public CollisionInfo getClosestCollision(Line trajectory){
        return collidables.stream().map(c -> {
            Point p = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if (p == null) return null;
            return new CollisionInfo(p, c);
        })
                .filter(c -> c != null )
                .min((c1, c2) -> {
                double d1 = trajectory.start().distance(c1.collisionPoint());
                double d2 = trajectory.start().distance(c2.collisionPoint());
                return Double.compare(d1,d2);
                })
        .orElse(null);

   }
}
