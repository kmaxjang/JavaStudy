package com.game.janggi.ex.ex1;

import com.game.janggi.ex.mod.Piece;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.mod.Piece.Type;;

public class GameRule {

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
  private int[] defaultpieceset = {//
      2700, 2330, 2350, 2780, //
      2612, 2141, 2672, //
      2203, 2223, 2243, 2263, 2283, //
      1206, 1226, 1246, 1266, 1286, //
      1617, 1148, 1677, //
      1709, 1339, 1359, 1789//
  };

  public enum SagPlan {
    MSMS(Type.MA, Type.SAG, Type.MA, Type.SAG), //
    MSSM(Type.MA, Type.SAG, Type.SAG, Type.MA), //
    SMMS(Type.SAG, Type.MA, Type.MA, Type.SAG), //
    SMSM(Type.SAG, Type.MA, Type.SAG, Type.MA);

    private int[] plan = {1010, 1020, 1060, 1070};

    private SagPlan(Type... type) {
      int i = 0;
      for (Type ms : type) {
        plan[i] += ms.code * 100;
        i++;
      }
    }

    public int[] getPlan(Piece.Group group) {
      int[] tmp = new int[plan.length];
      for (int i = 0; i < plan.length; i++) {
        tmp[i] = plan[i] + ((group == Piece.Group.HAN) ? 1009 : 0);
      }
      return tmp;
    }
  }

  public enum PieceCode {
    GROUP(0), //
    TYPE(1), //
    NOWPOINT(2), OLDPOINT(3), TAKEPIECE(4); //

    public final int code;

    private PieceCode(int code) {
      this.code = code;
    }
  };

  public GameRule() {}

  public void setPieceSet(int[] pieceset) {

  }

  public void setMaSagPosition(boolean taem, int choice) {
    int[] point = {10, 20, 60, 70};
    int[] masag = {4545, 4554, 5445, 5454};
    int piece = (taem) ? 1000 : 2000;
    int tmp = 0;
    int c = masag[choice % 4];
    for (int i = 0; i < masag.length; i++) {
      tmp = c % 10;
      c = c / 10;
      System.out.println("+" + (piece + (tmp * 100) + point[i]));
      // setPiece((piece + (tmp * 100) + point[i] + ((taem) ? 0 : 9)));
    }
  }
}
