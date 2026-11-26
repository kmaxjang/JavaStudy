package com.game.janggi.ex.interfacemod;

import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.interfacemod.Piece;

public interface Board {

public Iterrater<Piece> getPieceList();

public Piece getPiece(Point);

}
