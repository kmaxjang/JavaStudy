package com.game.janggi.ex;

import com.game.janggi.Piece;
import com.game.janggi.ex.util.Point;
import java.util.Hashtable;
import java.util.ArrayList;
import java.util.Iterator;

public class Board {
  // 장기말 목록
  private Hashtable<Point, Piece> piecelist = new Hashtable<>();
  // 한 궁좌표
  public final Point[] castleup = {
    Point.in(3, 0),
    Point.in(4, 0),
    Point.in(5, 0),
    Point.in(3, 1),
    Point.in(4, 1),
    Point.in(5, 1),
    Point.in(3, 2),
    Point.in(4, 2),
    Point.in(5, 2),
  };
  // 초 궁좌표
  public final Point[] castledown = {
    Point.in(3, 7),
    Point.in(4, 7),
    Point.in(5, 7),
    Point.in(3, 8),
    Point.in(4, 8),
    Point.in(5, 8),
    Point.in(3, 9),
    Point.in(4, 9),
    Point.in(5, 9),
  };

  public Board() {}

  public Piece getPiece(int x, int y) {
    return piecelist.get(Point.in(x, y));
  }

  public Piece getPiece(Point p) {
    return piecelist.get(p);
  }

  public boolean setMove(Piece piece, Point move) {
    return false;
  }

  public Iterator<Piece> getPieceList() {
    return piecelist.keySet().iterator();
  }

  public Iterator<Point> movable(Piece piece) {
    return null; // pm.moveable(this);
  }
}

/*
자리 정보

Point Point(불변)
piece null Piece(현재 장기말)
move null Piece waycode...(이동 통로)

waycode 



*/
