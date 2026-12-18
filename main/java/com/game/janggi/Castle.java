package com.game.janggi;

import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import java.util.HashMap;

public enum Castle {
  Wall(createWall()),
  Edge(createEdge()),
  Center(createCenter());

  private static HashMap<Point, Castle> castlezone = createCastle();
  private HashMap<Point, Move> zone;

  private Castle(HashMap<Point, Move> zone) {
    this.zone = zone;
  }
  /*
    private static boolean isZone(Point p) {
      return p.x > 2 && p.x < 6 && (p.y < 3 || p.y > 6);
    }
  */
  public static Castle zone(Point p) {  
    return castlezone.get(p);
  }

  public Move direction(Point p) {
    return zone.get(p);
  }

  public boolean isZone(Point p) {
    return zone.containsKey(p);
  }

  private static HashMap<Point, Move> createWall() {
    HashMap<Point, Move> wall = new HashMap<>();
    wall.put(Point.in(4, 0), Move.DOWN);
    wall.put(Point.in(5, 1), Move.LEFT);
    wall.put(Point.in(4, 2), Move.UP);
    wall.put(Point.in(3, 1), Move.RIGHT);
    wall.put(Point.in(4, 7), Move.DOWN);
    wall.put(Point.in(5, 8), Move.LEFT);
    wall.put(Point.in(4, 9), Move.UP);
    wall.put(Point.in(3, 8), Move.RIGHT);
    return wall;
  }

  private static HashMap<Point, Move> createEdge() {
    HashMap<Point, Move> edge = new HashMap<>();
    edge.put(Point.in(3, 0), Move.RIGHTDOWN);
    edge.put(Point.in(5, 0), Move.LEFTDOWN);
    edge.put(Point.in(5, 2), Move.LEFTUP);
    edge.put(Point.in(3, 2), Move.RIGHTUP);
    edge.put(Point.in(3, 7), Move.RIGHTDOWN);
    edge.put(Point.in(5, 7), Move.LEFTDOWN);
    edge.put(Point.in(5, 9), Move.LEFTUP);
    edge.put(Point.in(3, 7), Move.RIGHTUP);
    return edge;
  }

  private static HashMap<Point, Move> createCenter() {
    HashMap<Point, Move> center = new HashMap<>();
    center.put(Point.in(4, 1), Move.UP);
    center.put(Point.in(4, 8), Move.DOWN);
    return center;
  }

  private static HashMap<Point, Castle> createCastle() {
    HashMap<Point, Castle> castle = new HashMap<>();
    castle.put(Point.in(4, 0), Wall);
    castle.put(Point.in(5, 1), Wall);
    castle.put(Point.in(4, 2), Wall);
    castle.put(Point.in(3, 1), Wall);
    castle.put(Point.in(4, 7), Wall);
    castle.put(Point.in(5, 8), Wall);
    castle.put(Point.in(4, 9), Wall);
    castle.put(Point.in(3, 8), Wall);
    //
    castle.put(Point.in(3, 0), Edge);
    castle.put(Point.in(5, 0), Edge);
    castle.put(Point.in(5, 2), Edge);
    castle.put(Point.in(3, 2), Edge);
    castle.put(Point.in(3, 7), Edge);
    castle.put(Point.in(5, 7), Edge);
    castle.put(Point.in(5, 9), Edge);
    castle.put(Point.in(3, 7), Edge);
    //
    castle.put(Point.in(4, 1), Center);
    castle.put(Point.in(4, 8), Center);
    return castle;
  }
}
