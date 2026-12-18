package com.game.janggi.ex.ex1;

import java.util.Hashtable;
import java.util.Iterator;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.Piece;
import com.game.janggi.ex.util.Point;

public class DefaultBoard implements Board {

  private Hashtable<Point, Piece> piecelist = new Hashtable<>();

  public DefaultBoard() {

  }

  @Override
  public Iterator<Point> getPiecePointList() {
    return piecelist.keySet().iterator();
  }

  @Override
  public Piece getPiece(Point point) {
    return piecelist.get(point);
  }
  
  @Override
  public boolean isVacant(Point point) {
    return !piecelist.containsKey(point);
  }

}
