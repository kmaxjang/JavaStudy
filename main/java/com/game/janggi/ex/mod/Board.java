package com.game.janggi.ex.mod;

import java.util.Iterator;
import com.game.janggi.ex.util.Point;

public interface Board {

  public Iterator<Point> getPiecePointList();

  public Piece getPiece(Point point);

}
