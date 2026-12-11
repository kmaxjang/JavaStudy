package com.game.janggi.ex.piece;

import com.game.janggi.Group;
import com.game.janggi.Type;
import com.game.janggi.ex.mod.Piece;
import com.game.janggi.ex.util.Point;

// 장기말 기본정의 Piece인터페이스 구현
public class PieceSet implements Piece {

  private final int[] pieceinfo;
  private Point now_point = Point.in(0, 0);

  public PieceSet(int piece) {
    int[] tmp2 = new int[7];
    int count = 1000000;
    for (int a = 0; a < tmp2.length; a++) {
      System.out.println("숫자" + piece);
      tmp2[a] = piece / count;
      piece = piece % count;
      count = count / 10;
    }
    pieceinfo = tmp2;
  }

  public PieceSet(String piece) {
    char[] tmp = piece.toCharArray();
    int[] tmp2 = new int[tmp.length];
    for (int a = 0; a < tmp.length; a++) {
      tmp2[a] = tmp[a] - 0x30;
    }
    pieceinfo = tmp2;
  }

  @Override
  public Group group() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public Type type() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public int code() {
    // TODO Auto-generated method stub
    return 0;
  }
}
