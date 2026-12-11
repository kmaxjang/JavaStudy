package com.game.janggi.ex.piece;

import java.util.Iterator;

import com.game.janggi.ex.mod.Board;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Point;


public class Sa implements Moveable {


  public Sa() {

  }

  /*
   * null = 기록 다른편일땄1�7 = 기록 장군을1�7 아닐땄1�7= 기록
   */
  public Iterator moveable(Point nowpoint, Piece piece, Board board) {
    return null;
  }

  private boolean moveChack(Piece sa, Point p) {

    return false;
  }

}
