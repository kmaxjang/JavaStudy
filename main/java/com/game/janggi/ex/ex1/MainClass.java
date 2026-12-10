package com.game.janggi.ex.ex1;

import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.PieceBuild;
import com.game.janggi.ex.util.Point;

public class MainClass {

  public static void msg(String msg) {
    System.out.println(msg);
  }

  public static void main(String[] args) {
    msg("Janggi king");
    Point point = Point.in(0, 9);
    msg(point.toString());

    PieceBuild pb = new PieceBuild();
    pb.set("1732127");
    msg("1732127");

    Move[] way = Move.values();
    msg(way[0].toString());
    for (Move m : way) {
      msg(m.name());
    }

  }
}
