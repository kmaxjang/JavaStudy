package com.game.janggi.ex3.game.piece;

import com.game.janggi.Group;
import com.game.janggi.Type;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex3.game.Board;
import com.game.janggi.ex3.game.Msg;
import com.game.janggi.ex3.game.Piece;
import com.game.janggi.ex3.game.util.MovePoints;
import com.game.janggi.ex3.game.util.PieceSet;
import com.game.janggi.ex3.game.util.Piecebuild;

public final class Cha implements Piecebuild {

  private Board<Piece> board;
  private MovePoints movepoints;
  private Point piece_now_point;

  private Group group = Group.Cho;
  private Type piece = Type.Cha;

  // 예비 값
  private Piece tmppiece = null;
  private Point tmp;
  private Point tmp2;

  public Cha(Board<Piece> board, Group group, PieceSet piece, Point nowpoint) {
    this.board = board;
    piece_now_point = nowpoint;
    setting();
  }

  public boolean setMove(Point move) {
    boolean moveflag = movepoints.equals(move);
    if (moveflag) {
      piece_now_point = move;
    }
    return moveflag;
  }

  public MovePoints getMoveList() {
    return new MovePoints(movepoints);
  }

  private void setting() {
    int length = 21;
    switch (piece) {
      case Cha:
        length = 21;
        break;
      case Jol:
        length = 5;
        break;
      case King:
        length = 8;
        break;
      case Ma:
        length = 8;
        break;
      case Po:
        length = 14;
        break;
      case Sa:
        length = 9;
        break;
      case Sang:
        length = 8;
        break;
      default:
        break;
    }
    movepoints = new MovePoints(length);
  }

  private void moveChack() {
    switch (piece) {
      case Cha:
        // 차
        // 상 우 하 좌
        for (int w = 0; w < 4; w++) {
          tmp = piece_now_point;
          Move move = Move.UP.diagonal(w);
          while (true) {
            tmp = move.go(tmp);
            if (board.inLine(tmp)) {
              if (board.isPiece(tmp)) {
                if (!board.getPiece(tmp).equals(group)) {
                  // 기록
                  Msg.print("말" + tmp);
                  movepoints.add(tmp, "");
                }
              } else {
                // 기록
                Msg.print("공백" + tmp);
                movepoints.add(tmp, "");
                continue;
              }
            }
            break;
          }
        }
        // 궁
        boolean centerflag = true;
        tmp = piece_now_point;
        for (int edge = 0; edge < 4; edge++) {
          if (tmp.equals(palace_edge_point[edge]) || tmp.equals(palace_edge_point[edge + 4])) {
            int diagonal = (edge + 2) % 4;
            tmp = Move.UP.diagonal(diagonal).go(tmp);
            if (board.isPiece(tmp)) {
              if (!board.getPiece(tmp).equals(group)) {
                // 기록
                Msg.print("말" + tmp);
                movepoints.add(tmp, "");
              }
            } else {
              // 기록
              Msg.print("공백" + tmp);
              movepoints.add(tmp, "");
              tmp = Move.UP.diagonal(diagonal).go(tmp);
              if (board.isPiece(tmp)) {
                if (!board.getPiece(tmp).equals(group)) {
                  // 기록
                  Msg.print("말" + tmp);
                  movepoints.add(tmp, "");
                }
              } else {
                // 기록
                Msg.print("공백" + tmp);
                movepoints.add(tmp, "");
              }
            }
            centerflag = false;
            break;
          }
        }
        if (centerflag && tmp.equals(palace_center_point[0])
            || tmp.equals(palace_center_point[1])) {
          int edge = (tmp.y == 1) ? 0 : 4;
          for (int diagonal = edge; diagonal < edge + 4; diagonal++) {
            tmp = palace_edge_point[diagonal];
            if (board.isPiece(tmp)) {
              if (!board.getPiece(tmp).equals(group)) {
                // 기록
                Msg.print("말" + tmp);
                movepoints.add(tmp, "");
              }
            } else {
              // 기록
              Msg.print("공백" + tmp);
              movepoints.add(tmp, "");
            }
          }
        }
        break;
      case Po:
        // 포
        // 상 우 하 좌
        for (int w = 0; w < 4; w++) {
          tmp = piece_now_point;
          Move move = Move.UP.diagonal(w);
          while (true) {
            tmp = move.go(tmp);
            if (board.inLine(tmp)) {
              if (board.isPiece(tmp)) {
                if (!board.getPiece(tmp).equals(PieceSet.Po)) {
                  while (true) {
                    tmp = move.go(tmp);
                    if (board.inLine(tmp)) {
                      if (board.isPiece(tmp)) {
                        tmppiece = board.getPiece(tmp);
                        if (!tmppiece.equals(group) && !tmppiece.equals(PieceSet.Po)) {
                          // 기록
                          Msg.print("말" + tmp);
                          movepoints.add(tmp, "");
                        }
                      } else {
                        // 기록
                        Msg.print("공백" + tmp);
                        movepoints.add(tmp, "");
                        continue;
                      }
                    }
                    break;
                  }
                }
              } else {
                continue;
              }
            }
            break;
          }
        }
        // 궁
        tmp = piece_now_point;
        for (int edge = 0; edge < palace_edge_point.length; edge++) {
          if (tmp.equals(palace_edge_point[edge])) {
            tmp = palace_center_point[edge < 4 ? 0 : 1];
            if (board.isPiece(tmp) && !board.getPiece(tmp).equals(PieceSet.Po)) {
              tmp = palace_edge_point[(edge + 2) % 4 + (edge < 4 ? 0 : 4)];
              if (board.isPiece(tmp)) {
                tmppiece = board.getPiece(tmp);
                if (!tmppiece.equals(group) && !tmppiece.equals(PieceSet.Po)) {
                  // 기록
                  Msg.print("말" + tmp);
                  movepoints.add(tmp, "");
                }
              } else {
                // 기록
                Msg.print("공백" + tmp);
                movepoints.add(tmp, "");
              }
            }
            break;
          }
        }
        break;
      case Ma:
        // 마
        // 상 우 하 좌

        break;
      case Sang:
        // 상
        // 상 우 하 좌

        break;
      case Sa:
        // 사
        // 궁

        break;
      case Jol:
        // 졸
        // 좌 우

        break;
      case King:
        // 왕
        // 궁
        break;
    }
  }

  private void chessChack(Point kingpoint) {
    // 차 포 검사

  }
}
