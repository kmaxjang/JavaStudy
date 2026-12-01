package com.game.janggi.ex.ex1;

import java.util.Hashtable;
import java.util.Iterator;
import com.game.janggi.ex.ex1.GameRule.SagPlan;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.Piece;
import com.game.janggi.ex.util.Point;

public class DefaultBoard implements Board {

  private Hashtable<Point, Piece> piecelist = new Hashtable<>();

  public DefaultBoard(SagPlan cho, SagPlan han) {
    if (cho == null || han == null) {
      throw new NullPointerException("Plan not null");
    }



  }

  @Override
  public Iterator<Point> getPiecePointList() {
    return piecelist.keySet().iterator();
  }

  @Override
  public Piece getPiece(Point point) {
    return piecelist.get(point);
  }

}
