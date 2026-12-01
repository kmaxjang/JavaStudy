package com.game.janggi.ex.mod;

import com.game.janggi.ex.util.Point;

// 장기말 기록 인터페이스

public interface PieceSet extends Piece {

  public Point getNowPosition(); // 현위치

  public Point getOldPosition(); // 전위치

  public Piece.Type takePiece(); // 잡은말
}
