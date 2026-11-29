package com.game.janggi.ex.util;

import com.game.janggi.ex.util.Point;

// 이동좌표 계산
public enum Move {
  UP(0, -1), //
  RIGHTUP(1, -1), //
  RIGHT(1, 0), //
  RIGHTDOWN(1, 1), //
  DOWN(0, 1), //
  LEFTDOWN(-1, 1), //
  LEFT(-1, 0), //
  LEFTUP(-1, -1);

  public static final Move[] loop = {UP, RIGHT, DOWN, LEFT};

  private final int movex;
  private final int movey;

  private Move(int x, int y) {
    movex = x;
    movey = y;
  }

  public static Point go(Point p, Move... move) {
    Point mp = p;
    for (Move ms : move) {
      mp = ms.go(mp);
      if (mp == null) return null;
    }
    return mp;
  }

  public Point go(Point p) {
    return isScope(p) ? Point.in(p.x + movex, p.y + movey) : null;
  }

  // p에서 move 만큼 이동후 범위판단
  public boolean isScope(Point p) {
    if (p == null) return false;
    return scope(p.x + movex, -1, 9) && scope(p.y + movey, -1, 10);
  }

  public static boolean isScope(int p, int min, int max) {
    return p > min && p < max;
  }
}
