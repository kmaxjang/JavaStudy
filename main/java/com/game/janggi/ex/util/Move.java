package com.game.janggi.ex.util;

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

  private static final Move[] direction = Move.values();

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
    return Point.in(p.x + movex, p.y + movey);
  }

  // p에서 move쪽으로 이동후 범위판단
  public boolean isScope(Point p) {
    if (p == null) return false;
    return isScope(p.x + movex, -1, 9) && isScope(p.y + movey, -1, 10);
  }

  public static boolean isScope(int p, int min, int max) {
    return p > min && p < max;
  }

  public Move spin(int spin) {
    return direction[(ordinal() + spin) & 7];
  }

  // 절대값 동서남북
  public static Move orthogonal(int index) {
    return direction[((index & 3) << 1)];
  }
  // 절대값 대각선
  public static Move diagonal(int index) {
    return direction[((index & 3) << 1) + 1];
  }
  // 반대방향
  public Move reverse() {
    return direction[(ordinal() + 4) & 7];
  }
  // 시계방향
  public Move cw() {
    return direction[(ordinal() + 1) & 7];
  }
  // 반시계방향
  public Move ccw() {
    return direction[(ordinal() + 7) & 7];
  }
}
