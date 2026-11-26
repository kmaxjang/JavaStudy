package com.game.janggi.ex;

import java.util.ArrayList;
import java.util.Iterator;

import com.game.janggi.ex.util.Point;

public class Board {
  // 장기말 목록
  private ArrayList<Piece> piece_list = new ArrayList<Piece>();
  private ArrayList<Piece> orderlist = new ArrayList<Piece>();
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
    tmp = Point.in(x, y);
    return index(tmp);
  }

  public Piece getPiece(Point p) {
    return index(p);
  }

  private void setPiece(Piece piece) {
    if (piece != null) {
      piece_list.add(piece);
    }
  }

  public boolean setMove(Piece piece, Point move) {
    return false;
  }

  public Iterator<Piece> getPieceList() {
    return piece_list.iterator();
  }

  private Piece index(Point point) {

    return null;
  }

  public Iterator<Point> movable(Piece piece) {
    return null; // pm.moveable(this);
  }
}
