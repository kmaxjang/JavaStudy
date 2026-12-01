package com.game.janggi.ex3;


import com.game.janggi.ex3.game.Msg;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;

public class MainClass {

  public static void main(String[] args) {
    Msg.print("Java Study");
    Point p1 = Point.in(1, 1);
    Point p2 = Point.in(1, 1);
    Point p3 = Point.in(3, 3);
    Msg.print("comper " + p2);
    p1 = Move.UP.go(p2);
    Msg.print(p1.toString());

    // =======================================
    Msg.print("종료");
  }
}
