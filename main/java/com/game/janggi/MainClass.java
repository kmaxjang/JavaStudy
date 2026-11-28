package com.game.janggi;

import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex5.Room;
import com.game.janggi.ex5.Screen;
import java.util.Set;

public final class MainClass {

  public static void msg(String msg) {
    System.out.println(msg);
  }

  public static int result(int x, int y) {
    return (x / 30) + y;
  }

  public static void main(String[] args) {

    msg("자바연습 시작");
    Point p = Point.in(1, 1);
    Point mp;
    mp = Move.RIGHT.go(p);
    msg(Move.DOWN.go(mp).toString());
   mp = Move.LEFTDOWN.go(mp);
    msg(Move.UP.go(mp).toString());
    msg(p.toString());

    msg("마");
    mp = Move.UP.go(p);
    mp = Move.RIGHTUP.go(mp);
    mp = Move.LEFT.go(mp);
    mp = Move.go(Move.UP, Move.DOWN, Move.DOWN, Move.LEFT);
    msg(mp.toString());

int min, max;
int row,column;
// min = max - row
// max = min + row
// row = max
    int up, down;
    int input = 49, result = 0;
    up = input / 10;
    down = input % 10;
    msg("up" + up + " down" + down);

    result = (up * 10) + down;

    msg("result" + result);
    msg("++ " + result(10, 10));
    msg("+- " + result(10, -10));
    msg("-+ " + result(-10, 10));
    msg("-- " + result(-10, -10));
    msg("종료");
  }
}
/*
speed 1

시간
거리
프레임 60
fps

*/
