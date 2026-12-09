package com.game.janggi.ex.piece;

import java.util.Iterator;
import com.game.janggi.Piece;
import com.game.janggi.ex.Board;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class Ma implements PieceMove {

  public Ma() {}

  public Iterator<Point> moveable(Point nowpoint, Piece piece, Board board) {

    for (int d = 7; d < 14; d += 2) {
      Point tmp = nowpoint;
      if (Move.direction[d % 7].isScope(tmp)) {
        tmp = Move.direction[d % 7].go(tmp);
        if (board.getPiece(tmp) == null) {
          if (Move.direction[(d + 1) % 7].isScope(tmp)) {
            moveChack(Move.direction[(d + 1) % 7].go(tmp), piece, board);
          }
          if (Move.direction[(d - 1) % 7].isScope(tmp)) {
            moveChack(Move.direction[(d - 1) % 7].go(tmp), piece, board);
          }
        }
      }
    }
    return null;
  }

  private boolean moveChack(Point point, Piece ma, Board board) {
    tmp_piece = board.getPiece(p);
    if (tmp_piece == null) {
      points.add(p);
      return true;
    }
    if (ma.isTeam(tmp_piece)) {
      points.add(p);
    }
    return false;
  }
}
