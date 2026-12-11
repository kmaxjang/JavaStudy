package com.game.janggi.ex.piece;

import java.util.Iterator;

import com.game.janggi.ex.Board;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class King implements Moveable {

  private Board board;
  private Points points = new Points(8);
  private Point[] castle;
  private Piece tmp_piece;

  public King() {

  }

  /*
   * null = 기록 다른편일땄1�7 = 기록 장군을1�7 아닐땄1�7= 기록
   */

  private boolean moveChack(Piece king, Point p) {
    return false;
  }

  @Override
  public Iterator<MoveChose> moveable(Point nowpoint, Piece piece,
      com.game.janggi.ex.mod.Board board) {
    // TODO Auto-generated method stub
    return null;
  }
}
