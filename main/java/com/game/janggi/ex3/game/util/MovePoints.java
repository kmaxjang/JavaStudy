package com.game.janggi.ex3.game.util;

import java.util.HashMap;
import java.util.Iterator;

import com.game.janggi.ex.util.Point;

/*
 * 복사됨
 */
public class MovePoints {

  private HashMap<Point, String> list;
  private int limet = -1;
  private int length;

  public MovePoints(int length) {
    this.length = length;
  }

  public MovePoints(MovePoints mps) {
    // list = new HashMap<>(mps);
  }

  public void add(Point p, String msg) {
    list.put(p, "");
  }

  public boolean comper(Point p) {
    return list.containsKey(p);
  }

  public void reset() {
    limet = -1;
  }

  public int getLimet() {
    return limet;
  }

  public Iterator<Point> getIterate() {
    return new Iterator<Point>() {

      private int count = limet;
      private Point[] iter;
      {
        System.arraycopy(list, 0, iter, 0, limet);
      }

      @Override
      public boolean hasNext() {
        return (count < 0);
      }

      @Override
      public Point next() {
        Point tmp = iter[count];
        count--;
        return tmp;
      }

    };
  }
}
