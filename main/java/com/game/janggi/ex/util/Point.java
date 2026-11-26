package com.game.janggi.ex.util;

// 좌표

public class Point {

  private static Point[] pointlist = new Point[9 * 10];

  {
    for (int code = 0; code < (9 * 10); code++) {
      pointlist[code] = new Point(code);
    }
  }

  public final int X;
  public final int Y;
  public final int CODE;

  private Point(int code) {
    X = code / 10;
    Y = code % 10;
    CODE = code;
  }

  public static Point in(int code) {
    return pointlist[code];
  }

  public static Point in(int x, int y) {
    return pointlist[(y * 10) + x];
  }

  public int x() {
    return X;
  }

  public int y() {
    return Y;
  }

  public int code() {
    return CODE;
  }

  public boolean equals(Point p) {
    return this == p;
  }

  public boolean equals(int x, int y) {
    return (X == x && Y == y);
  }

  public String toString() {
    return String.format("%d%d", X, Y);
  }
}
