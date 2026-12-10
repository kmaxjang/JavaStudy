package com.game.janggi.ex.util;

import com.exproject.pattern.thread.Piece;
import com.game.janggi.Group;
import com.game.janggi.Type;
import com.game.janggi.ex.util.Point;

public class PieceBuild {

  private Group group;
  private Type type;
  private Point now;
  private Point old;
  private Type take = null;

  public void set(String piece) {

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

  public Group group() {
    return group;
  }

  public Type type() {
    return type;
  }

  public Point nowPosition() {
    return now;
  }

  public Point oldPosition() {
    return old;
  }

  public Type takeType() {
    return take;
  }

  public Piece createPiece(int piece) {
    return null;
  }

  public int createPieceCode(Piece piece, Point move, Type takepiece) {
    return 0;
  }
}
