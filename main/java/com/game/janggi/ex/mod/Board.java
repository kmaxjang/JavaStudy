package com.game.janggi.ex.mod;

import java.util.HashMap;
import java.util.Iterator;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.Piece;

public interface Board {

  HashMap<Point, Move> castle = new HashMap<>();

  static HashMap<Point, Move> createData() {
    HashMap<Point, Move> castle = new HashMap<>();
    castle.put(Point.in(3, 0), Move.RIGHTDOWN);
    castle.put(Point.in(3, 7), Move.RIGHTDOWN);
    castle.put(Point.in(5, 0), Move.LEFTDOWN);
    castle.put(Point.in(5, 7), Move.LEFTDOWN);
    castle.put(Point.in(5, 2), Move.LEFTUP);
    castle.put(Point.in(5, 9), Move.LEFTUP);
    castle.put(Point.in(3, 2), Move.RIGHTUP);
    castle.put(Point.in(3, 9), Move.RIGHTUP);
    castle.put(Point.in(4, 1), Move.UP); // Center
    castle.put(Point.in(4, 8), Move.UP); // Center
    return castle;
  }

  public Iterator<Point> getPiecePointList();

  public Piece getPiece(Point point);
  
  public boolean isVacant(Point point);

}
