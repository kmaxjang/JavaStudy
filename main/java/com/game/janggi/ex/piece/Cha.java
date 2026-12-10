package com.game.janggi.ex.piece;

import java.util.Iterator;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class Cha {
  private Points points = new Points(21);

  /*
   * 
   */
  public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
    Point tmp;
    for (int loop = 0; loop < Move.direction.length; loop += 2) {
      tmp = nowpoint;
      Move move = Move.direction[loop];
      while (move.isScope(tmp)) {
        tmp = move.go(tmp);
        if (!moveChack(tmp, piece, board)) {
          break;
        }
      }
    }
    Move move = Board.castle.get(nowpoint);
    if (move != null) {
      switch (move) {
        case UP:
          moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
          moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
          moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
          moveChack(Move.LEFTUP.go(nowpoint), piece, board);
          break;
        default:
          if (moveChack(tmp = move.go(nowpoint), piece, board)) {
            moveChack(move.go(tmp), piece, board);
          }
      }
    }
    // return points.getMovable();
    return null;
  }

  private boolean moveChack(Point p, Piece piece, Board board) {
    Piece tmp_piece = board.getPiece(p);
    if (tmp_piece == null) { // 빈공간
      // points.add(p);
      return true;
    }
    if (piece.isEnemy(tmp_piece)) { // 잡을수있는말
      // points.add(p);
    }
    return false;
  }
}
