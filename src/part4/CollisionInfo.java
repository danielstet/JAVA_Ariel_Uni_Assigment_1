package part4;

import part1.Point;

public class CollisionInfo {

    private Point collisionPoint;
    private Collidable collisionObject;

    public CollisionInfo(Point collisionPoint, Collidable collisionObject){
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
    }

    // the point at which the collision occurs.
    public Point collisionPoint(){
        return collisionPoint;
    }

    // the collidable object involved in the collision.
    public Collidable collisionObject(){
        return collisionObject;
    }
}
