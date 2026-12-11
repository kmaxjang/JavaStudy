package com.game.janggi.ex.ex1;

import com.game.janggi.Piece;
import com.game.janggi.ex.util.Point;
import com.game.janggi.Group;
import com.game.janggi.Type;

public class GameRule {

  public static final int BOARDX = 9;
  public static final int BOARDY = 10;

  // 한 궁좌표
  // 초 궁좌표 y=+7
  public final Point[] castle = {//
      Point.in(3, 0), // RIGHTDOWN
      Point.in(5, 0), // LEFTDOWN
      Point.in(5, 2), // LEFTUP
      Point.in(3, 2), // RIGHTUP
      Point.in(4, 1) // CENTER
  };

  // 장기말 기본정보
  private int[] defaultpiecebatch = {//
      2200, 2630, 2650, 2280, //
      2312, 2141, 2372, //
      2703, 2723, 2743, 2763, 2783, //
      1706, 1726, 1746, 1766, 1786, //
      1317, 1148, 1377, //
      1209, 1639, 1659, 1289//
  };

  public enum SangPlan {
    MSMS(Type.Ma, Type.Sang, Type.Ma, Type.Sang), //
    MSSM(Type.Ma, Type.Sang, Type.Sang, Type.Ma), //
    SMMS(Type.Sang, Type.Ma, Type.Ma, Type.Sang), //
    SMSM(Type.Sang, Type.Ma, Type.Sang, Type.Ma);

    private int[] plan = {1010, 1020, 1060, 1070};

    private SangPlan(Type... type) {
      int i = 0;
      for (Type piecetype : type) {
        plan[i] += piecetype.code * 100;
        i++;
      }
    }

    public int[] batch(Group group) {
      int[] tmp = new int[plan.length];
      for (int i = 0; i < plan.length; i++) {
        tmp[i] += plan[i] + (group == Group.Han ? 0 : 1009);
      }
      return tmp;
    }
  }

  public enum PieceCode {
    PIECE, //
    NOWPOINT, //
    OLDPOINT, //
    TAKETYPE;
  };

  public GameRule() {}

}
