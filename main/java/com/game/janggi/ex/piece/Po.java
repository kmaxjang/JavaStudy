package com.game.janggi.ex.piece;

import java.util.Iterator;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class Po implements Moveable {
  public Po() {

  }

  /*
   * null = 기록 다른편일땄1�7 = 기록 장군을1�7 아닐땄1�7= 기록
   */
  public Iterator moveable(Point nowpoint, Piece piece, Board board) {
    Point tmp;
    for (int loop = 0; loop < 4; loop++) {
      tmp = nowpoint;
      Move move = Move.diagonal(loop);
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
    return null;
  }

  private boolean moveChack(Point p, Piece piece, Board board) {

    return false;
  }

}
