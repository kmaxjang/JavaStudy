package com.game.janggi.ex.util;

import java.util.Iterator;
import com.game.janggi.ex.util.Point;

// 좌표들 기역
public class Points {

  private final int[] code; // 좌표코드
  private int limet = 0; // 현재용량
  // 최대용량 고정 mine 5 max 21

  public Points(int capacity) {
    if (capacity < 5) {
      capacity = 5;
    } else if (capacity > 21) {
      capacity = 21;
    }
    code = new int[capacity];
  }

  public int limet() {
    return limet;
  }

  public boolean add(Point p) {
    if (p == null) return false;
    code[limet] = p.code;
    limet++;
    return true;
  }

  public boolean add(int x, int y) {
    return add(Point.in(x, y));
  }

  public Iterator<Point> getMovable() {
    return new Iterator<Point>() {
      private int count = limet;

      public boolean hasNext() {
        return (count > 0);
      }

      public Point next() {
        count--;
        return Point.in(code[count]);
      }
    };
  }

  public void clear() {
    limet = 0;
  }
}
