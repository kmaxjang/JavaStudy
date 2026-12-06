package com.game.janggi;

import static com.game.janggi.Group.*;
import static com.game.janggi.Type.*;

public enum Piece {
  HanKing(Han, King), //
  HanCha(Han, Cha), //
  HanPo(Han, Po), //
  HanMa(Han, Ma), //
  HanSang(Han, Sang), //
  HanSa(Han, Sa), //
  HanJol(Han, Jol), //
  //
  ChoKing(Cho, King), //
  ChoCha(Cho, Cha), //
  ChoPo(Cho, Po), //
  ChoMa(Cho, Ma), //
  ChoSang(Cho, Sang), //
  ChoSa(Cho, Sa), //
  ChoByeong(Cho, Jol);

  private static final Piece[] piecelist = Piece.values();
  public final Group group;
  public final Type type;
  public final int code;

  private Piece(Group group, Type type) {
    this.group = group;
    this.type = type;
    this.code = group.code * 10 + type.code;
  }

  public static Piece fromCode(int code) {
    for (Piece piece : piecelist) {
      if (piece.code == code) {
        return piece;
      }
    }
    return null;
  }

  public boolean isEnemy(Piece piece) {
    return this.group != piece.group;
  }

  public boolean isPo() {
    return this.type == Type.Po;
  }
}
