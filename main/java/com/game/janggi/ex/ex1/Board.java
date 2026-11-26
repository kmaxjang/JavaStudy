package com.game.janggi.ex.ex1;

import com.game.janggi.ex.util.Point;

public class Board {
  // 한 궁좌표
  public final Point[] castleup = {
    Point.in(3, 0), // RIGHTDOWN
    Point.in(5, 0), // LEFTDOWN
    Point.in(5, 2), // LEFTUP
    Point.in(3, 2), // RIGHTUP
    Point.in(4, 1) // CENTER
  };
  // 초 궁좌표
  public final Point[] castledown = {
    Point.in(3, 7), // RIGHTDOWN
    Point.in(5, 7), // LEFTDOWN
    Point.in(5, 9), // LEFTUP
    Point.in(3, 9), // RIGHTUP
    Point.in(4, 8) // CENTER
  };

  private int[] defaultpieceset = {
    1700000, 1330300, 1350500, 1780800, //
    1612120, 1141410, 1672720, //
    1203030, 1223230, 1243430, 1263630, 1283830, //
    2206060, 2226260, 2246460, 2266660, 2286860, //
    2617170, 2148480, 2677770, //
    2709090, 2339390, 2359590, 2789890
  };
  
  private int[] masagplan {
    1010100, 1020200, 1060600,1070700,//
    2019190, 2029290, 2069690, 2079790
  };
  
  private int[] mama={4545,4554,5454,5445};

  public Board() {
  int setma = mama[0];
  for(int i=0; i <4; i++){
    masagplan[i] += (setma%10)*100000;
    setma /= 10;
  }

  }
}
