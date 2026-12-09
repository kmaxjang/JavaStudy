package com.game.janggi.ex.piece;

import java.util.Iterator;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class Po implements PieceMove {
  public Po() {

  }

  /*
   * null = 기록 다른편일땄1�7 = 기록 장군을1�7 아닐땄1�7= 기록
   */
  public Iterator<Point> moveable(Point nowpoint, Piece piece, Board board) {
    Point tmp;
    for (int loop = 0; loop < Move.direction.length; loop += 2) {
      tmp = nowpoint;
      Move move = Move.direction[loop];
      while (move.isScope(tmp)) {
        tmp = move.go(tmp);
        Piece hadle = board.getPiece(tmp);
        if (hadle != null) {
          if (hadle.isPo())
            break;
          tmp = move.go(tmp);
          while (move.isScope(tmp)) {
            tmp = move.go(tmp);
            hadle = board.getPiece(tmp);
            if (hadle != null) {
              if (hadle.isPo())
                break;
              moveChack(tmp, piece, board);
              break;
            }
          }
          break;
        }
      }
    }
    Move move = Board.castle.get(nowpoint);
    if (move != null) {
      switch (move) {
        case UP: // center
          break;
        default:
          tmp = move.go(nowpoint);
          Piece hadle = board.getPiece(tmp);
          if (hadle != null && !hadle.isPo()) {
            moveChack(move.go(tmp), piece, board);
          }
      }
    }
    return points.getMovable();
  }

  private boolean moveChack(Point p, Piece piece, Board board) {
    Piece tmp_piece = board.getPiece(p);
    if (tmp_piece == null) {
      // 빈공간
      points.add(p);
      return true;
    }
    if (!tmp_piece.isPo() && piece.isEnemy(tmp_piece)) {
      points.add(p);
    }
    return false;
  }
}
